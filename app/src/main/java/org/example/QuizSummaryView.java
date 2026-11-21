package org.example;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;

public class QuizSummaryView {
    public Scene getScene(Stage primaryWindow, int maxQuestions, int correctCount, Scene previouScene, Scene mainScene, int currentChapter) {
        BorderPane root = new BorderPane();
        VBox contentBox = new VBox();
        HBox buttonBox = new HBox();
        Label quizSum = new Label();
        quizSum.setFont(new Font("Arial", 18));
        Button prevButton = new Button("Go back to Chapter");
        Button mainButton = new Button("Go back to Library");
        Button nextButton = new Button("Go to Next Chapter");

        if((double) correctCount / maxQuestions >= .6) {
            quizSum.setText("You got " + correctCount + " Questions right out of " + maxQuestions + "\nYou have passed the quiz!");
            buttonBox.getChildren().addAll(
                    nextButton
            );
        } else {
            quizSum.setText("You got " + correctCount + " Questions right out of " + maxQuestions + "\nYou have failed the quiz!");
        }

        buttonBox.getChildren().addAll(
                prevButton,
                mainButton
        );

        contentBox.getChildren().addAll(
          buttonBox,
          quizSum
        );

        prevButton.setOnAction(e -> {
        primaryWindow.setScene(previouScene);
        });

        mainButton.setOnAction(e -> {
        primaryWindow.setScene(mainScene);
        });

        nextButton.setOnAction(e -> {

        });

        root.setCenter(contentBox);
        root.setAlignment(quizSum, Pos.TOP_CENTER);
        return new Scene(root, 800, 600);
    }
}