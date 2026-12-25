
package edu.haramaya.cosc3053.day26;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class Day26Engine {

    public static void main(String[] args) {

        // TODO 26.1: Initialize core components
        System.out.println(
                "=== DAY 26: STAGE, SCENE & SCENE GRAPH TOPOLOGY ==="
        );

        // TODO 26.2: Execute task logic
        Application.launch(Day26App.class, args);

        // TODO 26.3: Output confirmation results
        System.out.println("Execution Completed Successfully.");
    }

    // JavaFX Application
    public static class Day26App extends Application {

        @Override
        public void start(Stage stage) {

            // Create child nodes
            Label title = new Label(
                    "Welcome to Day 26!"
            );

            Label description = new Label(
                    "Understanding Stage, Scene and Nodes"
            );

            Button button = new Button(
                    "JavaFX is Working!"
            );

            // Create parent node
            VBox root = new VBox(15);

            // Configure parent layout
            root.setPadding(new Insets(30));

            // Add children to parent
            root.getChildren().addAll(
                    title,
                    description,
                    button
            );

            // Create Scene
            Scene scene = new Scene(root, 500, 300);

            // Configure Stage
            stage.setTitle(
                    "Day 26 - Scene Graph Topology"
            );

            stage.setScene(scene);

            // Display window
            stage.show();
        }
    }
}

