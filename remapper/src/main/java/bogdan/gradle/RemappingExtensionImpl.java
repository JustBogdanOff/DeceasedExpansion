package bogdan.gradle;

import org.gradle.api.Project;
import org.gradle.api.artifacts.Configuration;
import org.gradle.api.artifacts.Dependency;
import org.gradle.api.invocation.Gradle;
import org.gradle.api.provider.Provider;

import javax.inject.Inject;
import java.io.File;
import java.util.*;

public abstract class RemappingExtensionImpl extends RemappingExtension {
    private File mapping;

    protected abstract @Inject Project getProject();

    protected abstract @Inject Gradle getGradle();

    @Inject
    public RemappingExtensionImpl() {}

    private static String getTaskName(Side side){
        return switch (side) {
            case common -> "_remap_common_mod_";
            case client -> "_remap_client_mod_";
            case server -> "_remap_server_mod_";
            default -> "_remap_mod_";
        };
    }

    private static final Map<String, String> adjustments = new HashMap<>();

    public void renameModFiles(){
        for(var side : Side.values()){
            for(var file : findMods(side)){
                adjustModFile(file);
            }
        }
    }

    public void adjustModFileName(String original, String adjusted){
        System.out.printf("[DC++] Adding mod filename adjustment: %s -> %s%n", original, adjusted);
        adjustments.put(original, adjusted);
    }

    private File[] findMods(Side side){
        var maybeDir = getProject().file(side.path);
        if (maybeDir.isDirectory()) {
            var fileList = maybeDir.listFiles();

            if (fileList != null) {
                System.out.printf("[DC++] Found folder '%s' with %d files%n", side.path, fileList.length);
                return fileList;
            }
            else {
                System.err.printf("[DC++] %s is empty!%n", side.path);
            }
        } else System.err.printf("[DC++] Missing %s!%n", side.path);

        return new File[]{};
    }

    private String adjustModFile(File file){
        if (!file.getName().endsWith(".jar")) return "";


        var fileName = file.getName().substring(0, file.getName().length() - 4).replace(' ', '-').replace('_', '-');

        var changes = new HashMap<>(adjustments);
        if(changes.containsKey(fileName)){
            var newName = changes.remove(fileName);
            file.renameTo(new File("%s/%s.jar".formatted(file.getParentFile().getPath(), newName)));

            return newName;
        }
        else{
            file.renameTo(new File("%s/%s.jar".formatted(file.getParentFile().getPath(), fileName)));
            int lastDash = fileName.lastIndexOf('-');

            if(lastDash == fileName.length() - 1) {
                System.err.printf("[DC++] %s has a '-' at the end%n", fileName);
                return "";
            }

            if (lastDash == -1) {
                System.err.printf("[DC++] %s missing '-'%n", fileName);
                return "";
            }

            return fileName;
        }
    }

    public List<Provider<Dependency>> addMods(Side side) {
        List<Provider<Dependency>> ret = new ArrayList<>();
        for (var file : findMods(side)) {
            var fileName = adjustModFile(file);
            if(fileName.isEmpty()) continue;

            var lastDash = fileName.lastIndexOf('-');
            var dep = getProject().getDependencies().create("%s:%s:%s".formatted(side.side, fileName.substring(0, lastDash), fileName.substring(lastDash + 1)));

            Configuration self = getProject().getConfigurations().detachedConfiguration(dep);
            self.setTransitive(false);

            var deps = getProject().getConfigurations().detachedConfiguration(dep);
            var libraries = deps.minus(self);

            final var lambdaFileName = fileName;
            var remapModTask = getProject().getTasks().register(RemappingExtensionImpl.getTaskName(side) + Integer.toHexString(fileName.hashCode()), RemapMod.class, fileName);
            remapModTask.configure(it -> {
                it.getMod().set(self.getSingleFile());
                it.getLibraries().setFrom(libraries);
                it.getMap().setFrom(getProject().files(mapping));
                it.setGroup("modpack setup remap tasks");
                it.setDescription("Remapper task for mod file %s/%s".formatted(side.path, lambdaFileName));
            });

            ret.add(remapModTask.map(it -> getProject().getDependencies().create(getProject().files(it.getOutput()))));
        }

        return ret;
    }

    public List<Provider<Dependency>> addModpack(File map){
        mapping = map;
        List<Provider<Dependency>> ret = new ArrayList<>();
        List<String> taskNames = getGradle().getStartParameter().getTaskNames();
        for(var name : taskNames){
            if(name.contains("clean") || name.contains("renameModFiles")) return List.of();

            if (name.contains("client")) {
                ret.addAll(addMods(Side.client));
            } else if (name.contains("server")) {
                ret.addAll(addMods(Side.server));
            } else {
                ret.addAll(addMods(Side.client));
                ret.addAll(addMods(Side.server));
            }

            break;
        }
        ret.addAll(addMods(Side.common));

        return ret;
    }
}
