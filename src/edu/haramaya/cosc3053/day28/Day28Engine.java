
package edu.haramaya.cosc3053.day28;

public class Day28Engine {

    public static void main(String[] args) {

        // TODO 28.1: Initialize core components
        String[][] formMatrix = {
                {"Student ID", "Full Name"},
                {"Email", "Department"},
                {"Register Student", ""}
        };

        // TODO 28.2: Execute task logic and validate invariants
        int rows = formMatrix.length;
        int columns = formMatrix[0].length;

        if (rows != 3 || columns != 2) {
            throw new IllegalStateException("Invalid form matrix dimensions.");
        }

        for (String[] row : formMatrix) {
            if (row.length != columns) {
                throw new IllegalStateException("Invalid matrix structure.");
            }
        }

        if (!formMatrix[2][0].equals("Register Student")) {
            throw new IllegalStateException("Register button position is incorrect.");
        }

        // TODO 28.3: Output confirmation results
        System.out.println(
                "=== DAY 28: GRID LAYOUT PANES — GRIDPANE 2D MATRIX FORM LAYOUTS ==="
        );

        System.out.println("Execution Completed Successfully.");
    }
}

