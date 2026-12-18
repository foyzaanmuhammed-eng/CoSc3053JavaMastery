
package edu.haramaya.cosc3053.day24;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class Day24Engine {

    // Student record model
    record Student(int id, String name,
                   String department, double cgpa) {

        // Transform CGPA into performance category
        String getPerformance() {
            if (cgpa >= 3.75) {
                return "EXCELLENT";
            } else if (cgpa >= 3.50) {
                return "VERY GOOD";
            } else if (cgpa >= 3.00) {
                return "GOOD";
            } else {
                return "SATISFACTORY";
            }
        }

        // Convert student into CSV format
        String toCsv() {
            return id + "," + name + "," + department
                    + "," + cgpa + "," + getPerformance();
        }
    }

    // Processing result
    record ProcessingResult(int totalRecords,
                            int selectedRecords) {
    }

    // Create sample input CSV file
    static void createSampleCsv(Path inputFile)
            throws IOException {

        try (BufferedWriter writer =
                     Files.newBufferedWriter(
                             inputFile,
                             StandardCharsets.UTF_8)) {

            writer.write("id,name,department,cgpa");
            writer.newLine();

            writer.write("1001,Ahmed,Computer Science,3.85");
            writer.newLine();

            writer.write("1002,Ali,Information Technology,2.75");
            writer.newLine();

            writer.write("1003,Fatima,Software Engineering,3.90");
            writer.newLine();

            writer.write("1004,Omar,Computer Science,2.50");
            writer.newLine();

            writer.write("1005,Sara,Information Technology,3.65");
        }
    }

    // Parse one CSV record
    static Student parseStudent(String line) {

        String[] fields = line.split(",", -1);

        if (fields.length != 4) {
            throw new IllegalArgumentException(
                    "Invalid CSV record: " + line
            );
        }

        int id = Integer.parseInt(fields[0].trim());
        String name = fields[1].trim();
        String department = fields[2].trim();
        double cgpa = Double.parseDouble(fields[3].trim());

        if (id <= 0 || name.isEmpty()
                || department.isEmpty()
                || !Double.isFinite(cgpa)
                || cgpa < 0.0 || cgpa > 4.0) {

            throw new IllegalArgumentException(
                    "Invalid student data: " + line
            );
        }

        return new Student(id, name, department, cgpa);
    }

    // Read, filter, transform and write CSV records
    static ProcessingResult processCsv(
            Path inputFile,
            Path outputFile,
            double minimumCgpa) throws IOException {

        if (!Double.isFinite(minimumCgpa)
                || minimumCgpa < 0.0
                || minimumCgpa > 4.0) {

            throw new IllegalArgumentException(
                    "Invalid minimum CGPA"
            );
        }

        int totalRecords = 0;
        int selectedRecords = 0;

        try (
                BufferedReader reader =
                        Files.newBufferedReader(
                                inputFile,
                                StandardCharsets.UTF_8
                        );

                BufferedWriter writer =
                        Files.newBufferedWriter(
                                outputFile,
                                StandardCharsets.UTF_8
                        )
        ) {

            // Read and validate CSV header
            String header = reader.readLine();

            if (!"id,name,department,cgpa".equals(header)) {
                throw new IllegalArgumentException(
                        "Invalid CSV header"
                );
            }

            // Write transformed CSV header
            writer.write(
                    "id,name,department,cgpa,performance"
            );
            writer.newLine();

            String line;

            // Process records one at a time
            while ((line = reader.readLine()) != null) {

                if (line.isBlank()) {
                    continue;
                }

                totalRecords++;

                // Parse CSV record
                Student student = parseStudent(line);

                // Filter students
                if (student.cgpa() >= minimumCgpa) {

                    // Transform and write record
                    writer.write(student.toCsv());
                    writer.newLine();

                    selectedRecords++;
                }
            }
        }

        return new ProcessingResult(
                totalRecords,
                selectedRecords
        );
    }

    public static void main(String[] args) {

        // TODO 24.1: Initialize core components

        Path inputFile = Path.of("students.csv");

        Path outputFile = Path.of(
                "processed_students.csv"
        );

        try {

            // Create input CSV
            createSampleCsv(inputFile);

            // TODO 24.2: Execute task logic

            ProcessingResult result = processCsv(
                    inputFile,
                    outputFile,
                    3.50
            );

            // Validate processing invariants
            if (result.totalRecords() != 5) {
                throw new IllegalStateException(
                        "Expected 5 input records"
                );
            }

            if (result.selectedRecords() != 3) {
                throw new IllegalStateException(
                        "Expected 3 selected records"
                );
            }

            if (!Files.exists(outputFile)
                    || Files.size(outputFile) == 0) {

                throw new IllegalStateException(
                        "Output CSV was not created"
                );
            }

            // Validate output record count
            int outputLines = 0;

            try (BufferedReader reader =
                         Files.newBufferedReader(
                                 outputFile,
                                 StandardCharsets.UTF_8
                         )) {

                while (reader.readLine() != null) {
                    outputLines++;
                }
            }

            if (outputLines != 4) {
                throw new IllegalStateException(
                        "Expected header plus 3 records"
                );
            }

            // TODO 24.3: Output confirmation results

            System.out.println(
                    "=== DAY 24: FILE I/O SYNTHESIS — STREAMING CSV PROCESSOR ENGINE ==="
            );

            System.out.println(
                    "Execution Completed Successfully."
            );

        } catch (IOException e) {

            throw new RuntimeException(
                    "CSV processing failed: " + e.getMessage(),
                    e
            );
        }
    }
}

