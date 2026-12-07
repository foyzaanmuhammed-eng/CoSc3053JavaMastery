package edu.haramaya.cosc3053.day01;

public class EnvironmentDiagnostic {
    public static void main(String[] args) {
        System.out.println("============================================= ");
        System.out.println("HARAMAYA CS:  DAY01==========");
        System.out.println("========================================");
        System.out.println("java version: " + System.getProperty("java.version"));
        System.out.println("java vendor: " + System.getProperty("java.vendor"));
        System.out.println("Os name: " + System.getProperty("os.name"));
        System.out.println("Os Arch: " + System.getProperty("os.arch"));
        System.out.println("Os version: " + System.getProperty("os.version"));
        System.out.println("User name: " + System.getProperty("user.name"));
        System.out.println("=============================================");

    }
}
