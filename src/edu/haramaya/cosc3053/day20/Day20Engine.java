
package edu.haramaya.cosc3053.day20;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;

public class Day20Engine {

    public static void main(String[] args) throws IOException {

        // TODO 20.1: Initialize core components
        Path directory = Path.of("day20-data");
        Path sourceFile = directory.resolve("original.bin");
        Path destinationFile = directory.resolve("copy.bin");

        Files.createDirectories(directory);

        System.out.println(
                "=== DAY 20: BYTE STREAMS — FILEINPUTSTREAM & FILEOUTPUTSTREAM ==="
        );

        // Create sample binary data, including non-text byte values
        byte[] originalData = {
                10, 20, 30, 40, 50, 0, 127, -1
        };

        // Write sample data to the source file
        try (FileOutputStream output =
                     new FileOutputStream(sourceFile.toFile())) {

            output.write(originalData);
        }

        // TODO 20.2: Read source and copy its bytes
        int totalBytes = 0;
        byte[] buffer = new byte[1024];

        try (
                FileInputStream input =
                        new FileInputStream(sourceFile.toFile());

                FileOutputStream output =
                        new FileOutputStream(destinationFile.toFile())
        ) {
            int bytesRead;

            while ((bytesRead = input.read(buffer)) != -1) {
                output.write(buffer, 0, bytesRead);
                totalBytes += bytesRead;
            }
        }

        // Validate that both files contain identical bytes
        byte[] copiedData = Files.readAllBytes(destinationFile);

        if (!Arrays.equals(originalData, copiedData)) {
            throw new IOException("File copy validation failed!");
        }

        if (totalBytes != originalData.length) {
            throw new IOException("Incorrect number of bytes copied!");
        }

        // TODO 20.3: Output confirmation results
        System.out.println("Execution Completed Successfully.");
    }
}
