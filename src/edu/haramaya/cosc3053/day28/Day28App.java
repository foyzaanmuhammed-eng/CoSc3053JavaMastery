
package edu.haramaya.cosc3053.day28;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Day28App extends Application {

    @Override
    public void start(Stage stage) {

        // 1. Create GridPane
        GridPane grid = new GridPane();

        // 2. Configure spacing and padding
        grid.setHgap(15);
        grid.setVgap(15);
        grid.setPadding(new Insets(25));
        grid.setAlignment(Pos.CENTER);

        // 3. Create labels
        Label title = new Label("Student Registration Form");
        Label idLabel = new Label("Student ID:");
        Label nameLabel = new Label("Full Name:");
        Label emailLabel = new Label("Email:");
        Label departmentLabel = new Label("Department:");

        // 4. Create input fields
        TextField idField = new TextField();
        TextField nameField = new TextField();
        TextField emailField = new TextField();
        TextField departmentField = new TextField();

        idField.setPromptText("Enter student ID");
        nameField.setPromptText("Enter full name");
        emailField.setPromptText("Enter email address");
        departmentField.setPromptText("Enter department");

        // 5. Create register button
        Button registerButton = new Button("Register Student");

        // 6. Add title across two columns
        grid.add(title, 0, 0);
        GridPane.setColumnSpan(title, 2);

        // 7. Add first row
        grid.add(idLabel, 0, 1);
        grid.add(idField, 1, 1);

        // 8. Add second row
        grid.add(nameLabel, 0, 2);
        grid.add(nameField, 1, 2);

        // 9. Add third row
        grid.add(emailLabel, 0, 3);
        grid.add(emailField, 1, 3);

        // 10. Add fourth row
        grid.add(departmentLabel, 0, 4);
        grid.add(departmentField, 1, 4);

        // 11. Make button span two columns
        grid.add(registerButton, 0, 5);
        GridPane.setColumnSpan(registerButton, 2);

        registerButton.setMaxWidth(Double.MAX_VALUE);

        // 12. Button event
        registerButton.setOnAction(event -> {
            System.out.println("Student Registration Submitted!");
            System.out.println("ID: " + idField.getText());
            System.out.println("Name: " + nameField.getText());
            System.out.println("Email: " + emailField.getText());
            System.out.println("Department: " + departmentField.getText());
        });

        // 13. Create Scene and display Stage
        Scene scene = new Scene(grid, 650, 450);

        stage.setTitle("Day 28 - GridPane Registration Form");
        stage.setScene(scene);
        stage.show();
    }


}

