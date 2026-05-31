package bogdan.gradle;

public enum Side {
    common("./commonMods/", "common"),
    client("./commonMods/clientMods/", "client"),
    server("./commonMods/serverMods/", "server"),
    test("./testMods/", "test");

    Side(String relativePath, String sideName){
        path = relativePath;
        side = sideName;
    }

    public final String path;
    public final String side;
}
