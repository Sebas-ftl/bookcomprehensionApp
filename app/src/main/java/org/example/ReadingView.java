package org.example;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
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
    private Stage primaryWindow;

    public Scene getScene(Stage primaryWindow, Scene previouScene, Path chaptertxt, int chapterCount, Book selectedbook, Scene mainScene, int currentChapter){
        this.primaryWindow = primaryWindow;
        // Page prepping
        try {
            chapterText = Files.readString(chaptertxt);
        }catch(IOException e){
            chapterText ="error reading file";
            e.printStackTrace();
        }

        String[] words = chapterText.split("\\s+");
        List<String> pages = new ArrayList<>();

        for (int i=0; i<words.length; i+=160) {
            int end = Math.min(i + 160, words.length);

            String pageText = String.join(" ", Arrays.copyOfRange(words, i, end));
            pages.add(pageText);
        }
        if (pages.isEmpty()) {
            pages.add("");
        }
        currentPage = 0;

        BorderPane root = new BorderPane();
        root.getStyleClass().add("cozy-root");
        Text chapterTitle = new Text(chaptertxt.getFileName().toString());
        chapterTitle.getStyleClass().add("section-title");
        HBox header = new HBox(chapterTitle);
        header.getStyleClass().add("top-bar");
        root.setTop(header);

        HBox pageContainer = new HBox(24);
        pageContainer.setAlignment(Pos.CENTER);
        Label leftPage = new Label(pages.get(currentPage));
        Label rightPage = new Label(currentPage + 1 < pages.size()
                ? pages.get(currentPage + 1) : "");
        Button nextPage = new Button("Next");
        Button prevPage = new Button("Previous");
        Button backButton = new Button("Back");
        Button quizButton = new Button("Start Quiz");
        nextPage.getStyleClass().add("primary-button");
        prevPage.getStyleClass().add("secondary-button");
        backButton.getStyleClass().add("secondary-button");
        quizButton.getStyleClass().add("primary-button");

        HBox buttonBox = new HBox(16);
        buttonBox.setAlignment(Pos.CENTER);
        buttonBox.setPadding(new Insets(16));
        buttonBox.getChildren().add(prevPage);
        buttonBox.getChildren().add(nextPage);
        if (currentPage + 2 >= pages.size()) {
            buttonBox.getChildren().remove(nextPage);
            buttonBox.getChildren().add(quizButton);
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
                    if (!buttonBox.getChildren().contains(quizButton)) {
                        buttonBox.getChildren().add(quizButton);
                    }
                }
            }
        });
        

        prevPage.setOnAction(e -> {
            if (currentPage >= 2) {
                finishCurrentPage(true);
                currentPage -= 2;
                updatePageText(pages, leftPage, rightPage);
                startPageTimer();
                if (buttonBox.getChildren().remove(quizButton)) {
                    buttonBox.getChildren().add(nextPage);
                }
            }
        });

        quizButton.setOnAction(e -> {
            finishCurrentPage(false);
            QuizView quizMode =  new QuizView();
            primaryWindow.setScene(quizMode.getScene(primaryWindow, chapterCount, selectedbook, previouScene, mainScene, currentChapter));
        });
        // formatting content
        leftPage.setWrapText(true);
        rightPage.setWrapText(true);
        leftPage.setAlignment(Pos.TOP_LEFT);
        rightPage.setAlignment(Pos.TOP_LEFT);
        leftPage.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        rightPage.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
        HBox.setHgrow(leftPage, Priority.ALWAYS);
        HBox.setHgrow(rightPage, Priority.ALWAYS);
        leftPage.getStyleClass().add("reading-page");
        rightPage.getStyleClass().add("reading-page");

        pageContainer.getChildren().addAll(
            leftPage,
            rightPage
        );

        VBox contentBox = new VBox(18);
        contentBox.setAlignment(Pos.CENTER);
        contentBox.setPadding(new Insets(20, 32, 24, 32));
        VBox.setVgrow(pageContainer, Priority.ALWAYS);
        contentBox.getChildren().addAll(
            pageContainer,
            buttonBox
        );

        HBox footer = new HBox(backButton);
        footer.setPadding(new Insets(0, 24, 18, 24));
        root.setCenter(contentBox);
        root.setBottom(footer);
        BorderPane.setMargin(header, Insets.EMPTY);
        Scene scene = new Scene(root, 1280, 800);
        CozyTheme.apply(scene);
        leftPage.prefWidthProperty().bind(scene.widthProperty().subtract(100).divide(2));
        rightPage.prefWidthProperty().bind(scene.widthProperty().subtract(100).divide(2));
        leftPage.prefHeightProperty().bind(scene.heightProperty().subtract(190));
        rightPage.prefHeightProperty().bind(scene.heightProperty().subtract(190));
        startPageTimer();
        return scene;
    }

    private void updatePageText(List<String> pages, Label leftPage, Label rightPage) {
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
        reminder.initOwner(primaryWindow);
        reminder.setTitle("Reading Reminder");
        reminder.setHeaderText("A little reading nudge");
        reminder.setContentText(message);
        CozyTheme.apply(reminder);
        reminder.show();
    }
}
