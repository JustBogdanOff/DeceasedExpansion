package bogdan.gradle;

import org.gradle.api.artifacts.Dependency;
import org.gradle.api.provider.Provider;

import java.io.File;
import java.util.List;

public abstract class RemappingExtension {
    public static Side common(){
        return Side.common;
    }

    public static Side client(){
        return Side.client;
    }

    public static Side server(){
        return Side.server;
    }

    public static Side test(){
        return Side.test;
    }

    abstract List<Provider<Dependency>> addModpack(File mapping);
    abstract void adjustModFileName(String original, String adjusted);
    abstract void renameModFiles();
}
