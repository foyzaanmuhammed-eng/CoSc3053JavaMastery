
package edu.haramaya.cosc3053.day27;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class Day27Engine {

    public static void main(String[] args) {

        // TODO 27.1: Initialize core components
        System.out.println(
                "=== DAY 27: RESPONSIVE LAYOUT PANES — VBOX, HBOX & BORDERPANE ==="
        );

        // TODO 27.2: Execute task logic
        Application.launch(Day27App.class, args);

        // TODO 27.3: Output confirmation results
        System.out.println("Execution Completed Successfully.");
    }

    public static class Day27App extends Application {

        @Override
        public void start(Stage stage) {

            // TOP: Header using HBox
            Label heading = new Label(
                    "University Student Management System"
            );

            heading.setStyle(
                    "-fx-font-size: 20px; -fx-font-weight: bold;"
            );

            HBox top = new HBox(heading);
            top.setPadding(new Insets(20));
            top.setAlignment(Pos.CENTER);

            // LEFT: Navigation using VBox
            Button dashboard = new Button("Dashboard");
            Button students = new Button("Students");
            Button courses = new Button("Courses");
            Button settings = new Button("Settings");

            VBox left = new VBox(
                    15,
                    dashboard,
                    students,
                    courses,
                    settings
            );

            left.setPadding(new Insets(20));
            left.setPrefWidth(160);

            // CENTER: Main content using VBox
            Label title = new Label("Student Dashboard");

            Label description = new Label(
                    "Welcome to the student management system."
            );

            Button addStudent = new Button("Add Student");
            Button viewStudents = new Button("View Students");

            HBox actions = new HBox(
                    15,
                    addStudent,
                    viewStudents
            );

            VBox center = new VBox(
                    20,
                    title,
                    description,
                    actions
            );

            center.setPadding(new Insets(30));

            // RIGHT: Information panel
            Label information = new Label(
                    "System Information"
            );

            Label totalStudents = new Label(
                    "Total Students: 250"
            );

            VBox right = new VBox(
                    15,
                    information,
                    totalStudents
            );

            right.setPadding(new Insets(20));
            right.setPrefWidth(180);

            // BOTTOM: Footer using HBox
            Label footerText = new Label(
                    "Day 27 - JavaFX Layout Panes"
            );

            HBox bottom = new HBox(footerText);
            bottom.setPadding(new Insets(15));
            bottom.setAlignment(Pos.CENTER);

            // Create BorderPane
            BorderPane root = new BorderPane();

            root.setTop(top);
            root.setLeft(left);
            root.setCenter(center);
            root.setRight(right);
            root.setBottom(bottom);

            // Create Scene
            Scene scene = new Scene(root, 900, 550);

            // Configure Stage
            stage.setTitle(
                    "Day 27 - Responsive Layout Panes"
            );

            stage.setMinWidth(650);
            stage.setMinHeight(400);

            stage.setScene(scene);
            stage.show();
        }
    }
}
