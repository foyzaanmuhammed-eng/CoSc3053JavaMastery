
package edu.haramaya.cosc3053.day22;

import java.io.*;

public class Day22Engine {

    // Serializable Student class
    static class Student implements Serializable {

        private static final long serialVersionUID = 1L;

        private int id;
        private String name;
        private double cgpa;

        // This field will NOT be serialized
        private transient String password;

        public Student(int id, String name,
                       double cgpa, String password) {
            this.id = id;
            this.name = name;
            this.cgpa = cgpa;
            this.password = password;
        }
    }

    public static void main(String[] args) {

        // TODO 22.1: Initialize core components
        Student original = new Student(
                1001,
                "Ahmed",
                3.85,
                "secret123"
        );

        File file = new File("student.ser");

        try {

            // TODO 22.2: Serialize object to disk
            try (ObjectOutputStream output =
                         new ObjectOutputStream(
                                 new FileOutputStream(file))) {

                output.writeObject(original);
            }

            // Deserialize object from disk
            Student restored;

            try (ObjectInputStream input =
                         new ObjectInputStream(
                                 new FileInputStream(file))) {

                restored = (Student) input.readObject();
            }
// Display restored student information
            System.out.println("Student ID: " + restored.id);
            System.out.println("Student Name: " + restored.name);
            System.out.println("Student CGPA: " + restored.cgpa);
            // Validate serialization
            if (restored.id != 1001) {
                throw new IllegalStateException("ID mismatch");
            }

            if (!restored.name.equals("Ahmed")) {
                throw new IllegalStateException("Name mismatch");
            }

            if (restored.cgpa != 3.85) {
                throw new IllegalStateException("CGPA mismatch");
            }

            // Validate transient field
            if (restored.password != null) {
                throw new IllegalStateException(
                        "Transient field was serialized!"
                );
            }
            System.out.println(
                    "Restored Password: " + restored.password
            );

            System.out.println(
                    "Transient validation passed: "
                            + (restored.password == null)
            );

            if (!file.exists() || file.length() == 0) {
                throw new IllegalStateException(
                        "Serialization file is missing or empty"
                );
            }

            // TODO 22.3: Output confirmation results
            System.out.println(
                    "=== DAY 22: OBJECT SERIALIZATION & TRANSIENCE ==="
            );

            System.out.println(
                    "Execution Completed Successfully."
            );

        } catch (IOException | ClassNotFoundException e) {

            throw new RuntimeException(
                    "Serialization failed: " + e.getMessage(), e
            );
        }
    }
}
