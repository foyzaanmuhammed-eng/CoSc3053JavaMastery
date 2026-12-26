
package edu.haramaya.cosc3053.day29;

public class Day29Engine {

    public static void main(String[] args) {

        // TODO 29.1: Initialize core components
        String studentName = "Abdi";
        String studentId = "HU001";
        String department = "Computer Science";
        boolean activeStudent = true;

        // TODO 29.2: Execute task logic and validate invariants
        if (studentName.isBlank()
                || studentId.isBlank()
                || department.isBlank()) {

            throw new IllegalArgumentException(
                    "Student information cannot be empty."
            );
        }

        if (!activeStudent) {
            System.out.println("Student is not active.");
        }

        // TODO 29.3: Output confirmation results
        System.out.println(
                "=== DAY 29: UI CONTROLS — LABELS, TEXTFIELDS, BUTTONS & CHECKBOXES ==="
        );

        System.out.println("Execution Completed Successfully.");
    }
}

