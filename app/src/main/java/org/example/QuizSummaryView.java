package org.example;

import javafx.geometry.Pos;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;

public class QuizSummaryView {
    public Scene getScene(Stage primaryWindow, int maxQuestions, int correctCount, Scene previouScene,
            Scene mainScene, int currentChapter, int chapterCount, Book selectedBook) {
        BorderPane root = new BorderPane();
        root.getStyleClass().add("cozy-root");
        Text title = new Text("Quiz Results");
        title.getStyleClass().add("section-title");
        BorderPane header = new BorderPane(title);
        header.getStyleClass().add("top-bar");
        root.setTop(header);

        VBox contentBox = new VBox(24);
        contentBox.setAlignment(Pos.CENTER);
        contentBox.setPadding(new Insets(36));
        contentBox.getStyleClass().add("page-card");
        contentBox.setMaxWidth(780);
        HBox buttonBox = new HBox(14);
        buttonBox.setAlignment(Pos.CENTER);
        Label quizSum = new Label();
        quizSum.setWrapText(true);
        quizSum.getStyleClass().add("result-text");
        Button prevButton = new Button("Go back to Chapter");
        Button mainButton = new Button("Go back to Library");
        Button nextButton = new Button("Go to Next Chapter");
        prevButton.getStyleClass().add("secondary-button");
        mainButton.getStyleClass().add("secondary-button");
        nextButton.getStyleClass().add("primary-button");

        boolean passed = (double) correctCount / maxQuestions >= .6;
        if(passed) {
            quizSum.setText("You got " + correctCount + " Questions right out of " + maxQuestions + "\nYou have passed the quiz!");
            if (currentChapter < chapterCount) {
                buttonBox.getChildren().add(nextButton);
            } else {
                quizSum.setText(quizSum.getText() + "\nYou completed the last chapter.");
            }
        } else {
            quizSum.setText("You got " + correctCount + " Questions right out of " + maxQuestions + "\nYou have failed the quiz!");
        }

        buttonBox.getChildren().addAll(
                prevButton,
                mainButton
        );

        contentBox.getChildren().addAll(quizSum, buttonBox);

        prevButton.setOnAction(e -> {
        primaryWindow.setScene(previouScene);
        });

        mainButton.setOnAction(e -> {
        primaryWindow.setScene(mainScene);
        });

        nextButton.setOnAction(e -> openNextChapter(
                primaryWindow, previouScene, mainScene, currentChapter, chapterCount, selectedBook));

        root.setCenter(contentBox);
        Scene scene = new Scene(root, 1280, 800);
        CozyTheme.apply(scene);
        return scene;
    }

    private void openNextChapter(Stage primaryWindow, Scene chapterSelectScene, Scene mainScene,
            int currentChapter, int chapterCount, Book selectedBook) {
        try {
            List<Path> chapters = chapterSelect.getChapterPaths(selectedBook);
            int nextChapterIndex = currentChapter;
            if (nextChapterIndex >= chapterCount || nextChapterIndex >= chapters.size()) {
                throw new IOException("The next chapter is not available.");
            }

            ReadingView readingView = new ReadingView();
            primaryWindow.setScene(readingView.getScene(
                    primaryWindow,
                    chapterSelectScene,
                    chapters.get(nextChapterIndex),
                    chapterCount,
                    selectedBook,
                    mainScene,
                    currentChapter + 1));
        } catch (IOException e) {
            Alert error = new Alert(Alert.AlertType.ERROR);
            error.initOwner(primaryWindow);
            error.setTitle("Unable to Open Chapter");
            error.setHeaderText("The next chapter could not be opened.");
            error.setContentText(e.getMessage());
            CozyTheme.apply(error);
            error.showAndWait();
        }
    }
}