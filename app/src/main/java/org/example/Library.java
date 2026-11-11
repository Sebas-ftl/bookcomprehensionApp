package org.example;

import javafx.application.*;
import javafx.geometry.Pos;
import javafx.scene.*;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Library {


    public Scene getScene(Stage primaryWindow, Scene menuScene){
        StackPane root = new StackPane();

        // Elements
        Text title = new Text("Library");
        Button menuButton = new Button("Menu");

        // Books
        Button book1 = new Button("A Study in Scarlet");
        
        // Adding to Scene
        root.getChildren().add(title);
        root.getChildren().add(menuButton);
        root.getChildren().add(book1);


        // Positioning
        root.setAlignment(title, Pos.TOP_CENTER);
        root.setAlignment(menuButton, Pos.BOTTOM_CENTER);

        Scene scene = new Scene(root, 800, 600);

        // Buttons
        menuButton.setOnAction(e -> {
            primaryWindow.setScene(menuScene);
        });

        book1.setOnAction(e -> {
            ReadingView reading = new ReadingView();
            primaryWindow.setScene(reading.getScene(primaryWindow, scene));
        });

        return scene;
    }
}
