
package edu.haramaya.cosc3053.day19;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;

public class Day19Engine {

    public static void main(String[] args) throws IOException {

        // TODO 19.1: Initialize core components
        Path directory = Path.of("day19-data");
        Path file = directory.resolve("books.txt");

        // TODO 19.2: Execute task logic and validate invariants

        // Create directory if it does not exist
        Files.createDirectories(directory);

        // Write information into the file
        String content = "Java NIO.2 File Management";
        Files.writeString(file, content, StandardCharsets.UTF_8);

        // Check that directory and file exist
        if (!Files.isDirectory(directory)) {
            throw new IOException("Directory was not created!");
        }

        if (!Files.isRegularFile(file)) {
            throw new IOException("File was not created!");
        }

        // Read file contents
        String readContent = Files.readString(file, StandardCharsets.UTF_8);

        if (!content.equals(readContent)) {
            throw new IOException("File content validation failed!");
        }

        // Walk through the directory tree
        boolean fileFound;

        try (Stream<Path> paths = Files.walk(directory)) {
            fileFound = paths.anyMatch(path -> path.equals(file));
        }

        if (!fileFound) {
            throw new IOException("File was not found in directory tree!");
        }

        // TODO 19.3: Output confirmation results
        System.out.println("=== DAY 19: NIO.2 PATH & FILES ARCHITECTURE ===");
        System.out.println("Execution Completed Successfully.");
    }
}

