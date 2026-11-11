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
        
        // Adding to Scene
        root.getChildren().add(title);
        root.getChildren().add(menuButton);

        root.setAlignment(menuButton, Pos.BOTTOM_CENTER);

        menuButton.setOnAction(e -> {
            primaryWindow.setScene(menuScene);
        });
        Scene scene = new Scene(root, 800, 600);
        return scene;
    }
}
