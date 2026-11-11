package org.example;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

public class ReadingView {

    public Scene getScene(Stage primaryWindow, Scene libraryScene){
        StackPane root = new StackPane();

        
        Scene scene = new Scene(root, 800, 600);
        return scene;
    }
}
