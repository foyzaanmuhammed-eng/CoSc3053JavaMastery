
package edu.haramaya.cosc3053.day29;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Day29App extends Application {

    @Override
    public void start(Stage stage) {

        // 1. Create Labels
        Label title = new Label("Student Registration Form");

        Label nameLabel = new Label("Student Name:");
        Label idLabel = new Label("Student ID:");
        Label departmentLabel = new Label("Department:");

        // 2. Create TextFields
        TextField nameField = new TextField();
        nameField.setPromptText("Enter student name");

        TextField idField = new TextField();
        idField.setPromptText("Enter student ID");

        TextField departmentField = new TextField();
        departmentField.setPromptText("Enter department");

        // 3. Create CheckBox
        CheckBox activeCheckBox =
                new CheckBox("Active Student");

        // 4. Create Button
        Button registerButton = new Button("Register");

        // 5. Create a message Label
        Label resultLabel = new Label();

        // 6. Create GridPane
        GridPane grid = new GridPane();

        grid.setPadding(new Insets(15));
        grid.setHgap(12);
        grid.setVgap(15);

        grid.add(nameLabel, 0, 0);
        grid.add(nameField, 1, 0);

        grid.add(idLabel, 0, 1);
        grid.add(idField, 1, 1);

        grid.add(departmentLabel, 0, 2);
        grid.add(departmentField, 1, 2);

        // 7. Add CheckBox
        grid.add(activeCheckBox, 1, 3);

        // 8. Button click event
        registerButton.setOnAction(event -> {

            String name = nameField.getText().trim();
            String id = idField.getText().trim();
            String department = departmentField.getText().trim();

            boolean active = activeCheckBox.isSelected();

            if (name.isEmpty()
                    || id.isEmpty()
                    || department.isEmpty()) {

                resultLabel.setText(
                        "Error: Please complete all fields."
                );

            } else {

                resultLabel.setText(
                        "Registration successful! Welcome, " + name
                                + ". Active: " + active
                );

                System.out.println("Student Registered:");
                System.out.println("Name: " + name);
                System.out.println("ID: " + id);
                System.out.println("Department: " + department);
                System.out.println("Active: " + active);
            }
        });

        // 9. Create root layout
        VBox root = new VBox(
                15,
                title,
                grid,
                registerButton,
                resultLabel
        );

        root.setPadding(new Insets(20));
        root.setAlignment(Pos.CENTER_LEFT);

        // 10. Create Scene and Stage
        Scene scene = new Scene(root, 500, 350);

        stage.setTitle("Day 29 - Student Registration");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

