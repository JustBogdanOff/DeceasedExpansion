package bogdan.gradle;

import org.gradle.api.DefaultTask;
import org.gradle.api.file.ConfigurableFileCollection;
import org.gradle.api.file.RegularFileProperty;
import org.gradle.api.provider.Property;
import org.gradle.api.tasks.*;

import javax.inject.Inject;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;
import java.util.zip.ZipOutputStream;

@CacheableTask
public abstract class RemapMod extends DefaultTask {
    @InputFile
    @PathSensitive(PathSensitivity.RELATIVE)
    public abstract RegularFileProperty getMod();

    @Input
    public abstract Property<String> getModFileName();

    @InputFiles
    @CompileClasspath
    public abstract ConfigurableFileCollection getLibraries();

    @InputFiles
    @Classpath
    public abstract ConfigurableFileCollection getMap();

    @OutputFile
    public abstract RegularFileProperty getOutput();

    @TaskAction
    public void run() {
        var tempDir = getProject().getLayout().getBuildDirectory().dir("renamed/tmp/").get().getAsFile().toPath();
        var tempRemappedJar = tempDir.resolve(getModFileName().get() + "-remapped.jar").toFile();

        List<String> moreArgs = new ArrayList<>();
        getLibraries().forEach(it -> {
            moreArgs.add("--lib");
            moreArgs.add(it.getPath());
        });

        remapJar(getMod().getAsFile().get().getPath(), tempRemappedJar.getPath(), moreArgs);
        remapEmbeddedJars(tempDir, getMod().getAsFile().get(), tempRemappedJar, getOutput().getAsFile().get());
    }

    @Inject
    public RemapMod(String fileName){
        getModFileName().set(fileName);
        getOutput().convention(getProject().getLayout().getBuildDirectory().file("renamed/%s-remapped.jar".formatted(getModFileName().get())));
    }

    public void remapEmbeddedJars(
            Path tempDir,
            File inputJar,
            File remappedMainJar,
            File outputJar
    ) {

        var extractedDir = tempDir.resolve("input/");
        var remappedDir = tempDir.resolve("renamed/");
        byte[] buffer = new byte[1024];

        extractedDir.toFile().mkdirs();
        remappedDir.toFile().mkdirs();

        try(var zip = new ZipFile(inputJar)){
            if (zip.stream().filter(this::shouldRemap).findAny().isEmpty()) {
                outputJar.getParentFile().mkdirs();
                try(var fis = new FileInputStream(remappedMainJar)){
                    try(var fos = new FileOutputStream(outputJar)){
                        int length;
                        while ((length = fis.read(buffer)) > 0) {
                            fos.write(buffer, 0, length);
                        }
                    } catch (IOException io){
                        System.err.println("Encountered issue with output file: " + io.getMessage());
                    }
                } catch (IOException io){
                    System.err.println("Encountered issue with remapped file: " + io.getMessage());
                }

                return;
            }
        } catch (IOException io){
            System.err.println("Encountered issue with input file: " + io.getMessage());
        }


        Map<String, File> renamedEmbeds = new HashMap<>();
        try(var zis = new ZipInputStream(new FileInputStream(inputJar))){
            ZipEntry entry;

            while ((entry = zis.getNextEntry()) != null) {
                if (shouldRemap(entry)) {
                    var name = entry.getName();
                    var extractedFile = extractedDir.resolve(name).toFile();
                    extractedFile.getParentFile().mkdirs();
                    extractedFile.createNewFile();
                    try (FileOutputStream fos = new FileOutputStream(extractedFile)) {
                        int length;
                        while ((length = zis.read(buffer)) > 0) {
                            fos.write(buffer, 0, length);
                        }
                    }

                    var remappedFile = remappedDir.resolve(name).toFile();
                    remappedFile.getParentFile().mkdirs();

                    var tempRemapFile = tempDir.resolve("tmp/" + name).toFile();

                    remapJar(extractedFile.getPath(), tempRemapFile.getPath(), null);
                    remapEmbeddedJars(tempDir.resolve("tmp/"), extractedFile, tempRemapFile, remappedFile);
                    renamedEmbeds.put(name, remappedFile);
                }
                zis.closeEntry();
            }
        } catch (IOException io){
            System.err.println("Encountered issue with input file: " + io.getMessage());
        }

        outputJar.getParentFile().mkdirs();
        try(var zip = new ZipFile(remappedMainJar)){
            try(var zos = new ZipOutputStream(new FileOutputStream(outputJar))){
                var entries = zip.entries();

                while (entries.hasMoreElements()) {
                    var entry = entries.nextElement();
                    if (entry.isDirectory()) {
                        var dirEntry = new ZipEntry(entry.getName());
                        dirEntry.setTime(entry.getTime());

                        zos.putNextEntry(dirEntry);
                        zos.closeEntry();
                        continue;
                    }
                    var newEntry = new ZipEntry(entry.getName());
                    newEntry.setTime(entry.getTime());
                    zos.putNextEntry(newEntry);

                    File replacement = renamedEmbeds.get(entry.getName());
                    try (var fis = replacement != null ? new FileInputStream(replacement) : zip.getInputStream(entry)) {
                        int length;
                        while ((length = fis.read(buffer)) > 0) {
                            zos.write(buffer, 0, length);
                        }
                    }

                    zos.closeEntry();
                }
            }

        } catch (IOException io){
            System.err.println("Encountered issue with output file: " + io.getMessage());
            io.fillInStackTrace();
        }
    }

    private boolean shouldRemap(ZipEntry entry){
        return !entry.isDirectory() && entry.getName().startsWith("META-INF") && entry.getName().endsWith(".jar");
    }

    void remapJar(String inputPath, String outputPath, List<String> moreArgs){
        var rename = getProject().getProviders().exec(it -> {
            it.workingDir(getProject().getLayout().getBuildDirectory());
            it.setIgnoreExitValue(true);

            List<String> args = new ArrayList<>(List.of(
                    "java",
                    "-jar",
                    "../renamer/renamer-2.2.2-all.jar",
                    "--input",
                    inputPath,
                    "--output",
                    outputPath,
                    "--map",
                    getMap().getSingleFile().getPath(),
                    "--reverse",
                    "--naive-srg",
                    "--access-transformers",
                    "--store"
            ));

            if(moreArgs != null){
                args.addAll(moreArgs);
            }

            it.commandLine(args);
        });

        rename.getResult();

        String error = rename.getStandardError().getAsText().get();
        if(!error.isBlank())
            System.err.println(error);
    }
}