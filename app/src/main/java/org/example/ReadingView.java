package org.example;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextArea;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Duration;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ReadingView {

    private static final long MIN_READING_NANOS = 30_000_000_000L;
    private static final long MAX_READING_NANOS = 300_000_000_000L;

    // global vars
    private String chapterText;
    private int currentPage;
    private long pageStartedAtNanos;
    private boolean maxReadingReminderShown;
    private Timeline maxReadingReminder;

    public Scene getScene(Stage primaryWindow, Scene previouScene, Path chaptertxt, int chapterCount, Book selectedbook, Scene mainScene, int currentChapter){
        BorderPane root = new BorderPane();

        // Page prepping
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
        Button quizButton = new Button("Start Quiz");
        HBox buttonBox = new HBox(650);

        // Dynamic additions
        leftPage.setText(pages.get(currentPage));
        if (currentPage+1 < pages.size()) {
            rightPage.setText(pages.get(currentPage+1));
        } else {
            rightPage.setText("");
        }


        // functionality
        backButton.setOnAction(e -> {
            finishCurrentPage(false);
            primaryWindow.setScene(previouScene);
        });
        
        nextPage.setOnAction(e -> {
            if (currentPage + 2 < pages.size()) {
                finishCurrentPage(true);
                currentPage += 2;
                updatePageText(pages, leftPage, rightPage);
                startPageTimer();
                if(currentPage + 2 >= pages.size()) {
                    buttonBox.getChildren().remove(nextPage);
                    buttonBox.getChildren().add(quizButton);
                }
            }
        });
        

        prevPage.setOnAction(e -> {
            if (currentPage >= 2) {
                finishCurrentPage(true);
                currentPage -= 2;
                updatePageText(pages, leftPage, rightPage);
                startPageTimer();
            }
        });

        quizButton.setOnAction(e -> {
            QuizView quizMode =  new QuizView();
            primaryWindow.setScene(quizMode.getScene(primaryWindow, chapterCount, selectedbook, previouScene, mainScene, currentChapter));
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
        startPageTimer();
        return scene;
    }

    private void updatePageText(List<String> pages, TextArea leftPage, TextArea rightPage) {
        leftPage.setText(pages.get(currentPage));
        if (currentPage + 1 < pages.size()) {
            rightPage.setText(pages.get(currentPage + 1));
        } else {
            rightPage.setText("");
        }
    }

    private void startPageTimer() {
        pageStartedAtNanos = System.nanoTime();
        maxReadingReminderShown = false;
        maxReadingReminder = new Timeline(new KeyFrame(
                Duration.seconds(300.001),
                event -> showMaxReadingReminder()));
        maxReadingReminder.setCycleCount(1);
        maxReadingReminder.play();
    }

    private void finishCurrentPage(boolean remindIfTooShort) {
        if (maxReadingReminder != null) {
            maxReadingReminder.stop();
        }

        long readingTimeNanos = System.nanoTime() - pageStartedAtNanos;
        long pageNumber = currentPage / 2 + 1;
        System.out.printf("Reading page %d time: %.1f seconds%n",
                pageNumber, readingTimeNanos / 1_000_000_000.0);

        if (readingTimeNanos > MAX_READING_NANOS && !maxReadingReminderShown) {
            showMaxReadingReminder();
        } else if (remindIfTooShort && readingTimeNanos < MIN_READING_NANOS) {
            System.out.printf("Reading reminder: page %d was left before the minimum reading time.%n",
                    pageNumber);
            showReadingReminder(
                    "Please take a little more time to read this page before moving on.");
        }
    }

    private void showMaxReadingReminder() {
        maxReadingReminderShown = true;
        System.out.printf("Reading reminder: page %d reached the maximum reading time.%n",
                currentPage / 2 + 1);
        showReadingReminder(
                "It's been a while on this page. Take a moment to refocus and continue reading.");
    }

    private void showReadingReminder(String message) {
        Alert reminder = new Alert(Alert.AlertType.INFORMATION);
        reminder.setTitle("Reading Reminder");
        reminder.setHeaderText(null);
        reminder.setContentText(message);
        reminder.show();
    }
}
