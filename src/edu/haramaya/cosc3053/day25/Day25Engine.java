
package edu.haramaya.cosc3053.day25;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class Day25Engine {
    public static final String WELCOME_MESSAGE =
            "Welcome to JavaFX - Day 25!";

    public static void main(String[] args) {

        // TODO 25.1: Initialize core components
        System.out.println("=== DAY 25: OPENJFX BOOTSTRAPPING & APPLICATION LIFECYCLE ===");

        // TODO 25.2: Execute task logic and validate invariants
        Application.launch(Day25App.class, args);

        // TODO 25.3: Output confirmation results
        System.out.println("Execution Completed Successfully.");
    }

    // JavaFX Application class
    public static class Day25App extends Application {

        @Override
        public void start(Stage stage) {
            Label message = new Label(WELCOME_MESSAGE);
            // Create GUI components

            // Create a scene
            Scene scene = new Scene(message, 400, 250);

            // Configure the stage
            stage.setTitle("Day 25 - JavaFX Application");
            stage.setScene(scene);

            // Display the window
            stage.show();
        }
    }
}

