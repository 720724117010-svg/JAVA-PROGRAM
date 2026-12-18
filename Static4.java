class Configuration {
    static String appName;
    static String version;
    static int maxUsers;

    static {
        appName = "Student Management System";
        version = "2.0";
        maxUsers = 100;
        System.out.println("Application Initialized");
    }

    static void display() {
        System.out.println("Application Name: " + appName);
        System.out.println("Version: " + version);
        System.out.println("Maximum Users: " + maxUsers);
    }

    static void checkVersion(String v) {
        if (version.equals(v)) {
            System.out.println("Version Supported");
        } else {
            System.out.println("Version Not Supported");
        }
    }
}

public class Static4 {
    public static void main(String[] args) {
        Configuration.display();

        Configuration.checkVersion("2.0");
        Configuration.checkVersion("3.0");
    }
}