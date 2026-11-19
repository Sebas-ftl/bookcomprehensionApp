package org.example;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ReadingView {

    // global vars
    private String chapterText;
    private int currentPage;

    public Scene getScene(Stage primaryWindow, Scene previouScene, Path chaptertxt){
        BorderPane root = new BorderPane();

        // Page preping
        try {
            chapterText = Files.readString(chaptertxt);
        }catch(IOException e){
            chapterText ="error reading file";
            e.printStackTrace();
        }

        String[] words = chapterText.split("\\s+");
        List<String> pages = new ArrayList<>();

        for (int i=0; i<words.length; i+=300) {
            int end = Math.min(i + 300, words.length);

            String pageText = String.join(" ", Arrays.copyOfRange(words, i, end));
            pages.add(pageText);
        }
        currentPage = 0;

        // content
        HBox pageContainer = new HBox(20);
        TextArea leftPage = new TextArea();
        TextArea rightPage = new TextArea();
        Button nextPage = new Button("Next");
        Button prevPage = new Button("Previous");
        Button backButton = new Button("Back");

        // Dynamic additions
        leftPage.setText(pages.get(currentPage));
        if (currentPage+1 < pages.size()) {
            rightPage.setText(pages.get(currentPage+1));
        } else {
            rightPage.setText("");
        }


        // functionality
        backButton.setOnAction(e -> {
            primaryWindow.setScene(previouScene);
        });
        
        nextPage.setOnAction(e -> {
            if (currentPage + 2 < pages.size()) {
                currentPage += 2;
            }
            leftPage.setText(pages.get(currentPage));
            
            if (currentPage+1 < pages.size()) {
                rightPage.setText(pages.get(currentPage+1));
            } else {
                rightPage.setText("");
            }
        });
        

        prevPage.setOnAction(e -> {
            if (currentPage >= 2) {
                currentPage -= 2;
                
                leftPage.setText(pages.get(currentPage));
                if (currentPage +1 < pages.size()) {
                    rightPage.setText(pages.get(currentPage+1));
                } else {
                    rightPage.setText("");
                }
            }
        });


        // formatting content
        leftPage.setWrapText(true);
        leftPage.setEditable(false);
        rightPage.setWrapText(true);
        rightPage.setEditable(false);

        leftPage.setPrefHeight(500);
        rightPage.setPrefHeight(500);

        pageContainer.getChildren().addAll(
            leftPage,
            rightPage
        );
        HBox buttonBox = new HBox(650);
        buttonBox.getChildren().addAll(
            prevPage,
            nextPage
        );

        VBox contentBox = new VBox(15);
        contentBox.getChildren().addAll(
            pageContainer,
            buttonBox
        );

        // positioning / adding to root
            root.setCenter(contentBox);
            root.setBottom(backButton);
        //view
        Scene scene = new Scene(root, 800, 600);
        return scene;
    }
}
