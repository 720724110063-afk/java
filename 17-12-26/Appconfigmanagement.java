class Appconfigmanagement {

    static String appName;
    static String version;
    static int maxSessions;
    
    static {
        appName = "Smart Application";
        version = "2.0";
        maxSessions = 100;

        System.out.println("Configuration Initialized");
    }

    static void displayConfig() {

        System.out.println("Application Name: " + appName);
        System.out.println("Version: " + version);
        System.out.println("Maximum Sessions: " + maxSessions);
    }

    static void checkVersion(String check) {

        if (version.equals(check)) {
            System.out.println("Version " + check + " is Supported");
        } else {
            System.out.println("Version " + check + " is Not Supported");
        }
    }

    public static void main(String[] args) {

        Appconfigmanagement.displayConfig();

        System.out.println("----------------------");

        Appconfigmanagement.checkVersion("2.0");

        Appconfigmanagement.checkVersion("3.0");
    }
}
