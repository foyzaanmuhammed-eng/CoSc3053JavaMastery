
package edu.haramaya.cosc3053.day21;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;

public class Day21Engine {

    public static void main(String[] args) {

        // TODO 21.1: Initialize core components
        // Character streams using buffered reader and writer

        StringWriter stringWriter = new StringWriter();

        try (BufferedWriter writer =
                     new BufferedWriter(stringWriter)) {

            // TODO 21.2: Execute task logic

            // Write student information
            writer.write("Student ID: 1001");
            writer.newLine();

            writer.write("Name: Ahmed");
            writer.newLine();

            writer.write("Department: Computer Science");
            writer.newLine();

            writer.write("CGPA: 3.85");

            writer.flush();

            // Read the written textual data
            StringReader stringReader =
                    new StringReader(stringWriter.toString());

            try (BufferedReader reader =
                         new BufferedReader(stringReader)) {

                String line;
                int lineCount = 0;

                while ((line = reader.readLine()) != null) {
                    lineCount++;
                }

                // Validate invariants
                if (lineCount != 4) {
                    throw new IllegalStateException(
                            "Expected 4 lines, found " + lineCount
                    );
                }
            }

            // TODO 21.3: Output confirmation results

            System.out.println(
                    "=== DAY 21: CHARACTER STREAMS — BUFFEREDREADER & BUFFEREDWRITER ==="
            );

            System.out.println(
                    "Execution Completed Successfully."
            );

        } catch (IOException e) {
            System.err.println("File processing error: "
                    + e.getMessage());
        }
    }
}
