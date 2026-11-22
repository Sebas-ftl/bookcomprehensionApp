package org.example;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.scene.text.Text;
import org.jspecify.annotations.NonNull;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class chapterSelect {

    // global vars
    private int[] unlockedChapters;
    private int chapterCount;
    int currentChapter = 1;

    public Scene getScene(Stage primaryWindow, Scene previouScene, Book selectedbook){
        BorderPane root = new BorderPane();
        root.getStyleClass().add("cozy-root");

        //  Book Loading
        List<Path> chapters;
        try {
            chapters = getChapterPaths(selectedbook);
        } catch (java.io.IOException e) {
            System.err.println("Error reading chapter files: " + e.getMessage());
            chapters = List.of();
        }
        chapterCount = chapters.size();

        unlockedChapters = new int[chapterCount];
        for (int x=0; x < chapterCount; x++) {
            if (x == 0) {
                unlockedChapters[x] = 1;
            }
            unlockedChapters[x] = 0;
        }

        // content
        Text header = new Text("Select a chapter from " + selectedbook.getTitle());
        header.getStyleClass().add("section-title");
        Text chapterCountDisplay = new Text("Chapter Count: "+ chapterCount);
        chapterCountDisplay.getStyleClass().add("body-text");
        VBox chapterContainer = new VBox(5);
        chapterContainer.setAlignment(Pos.CENTER);
        Button backButton = new Button("Back");
        backButton.getStyleClass().add("secondary-button");

        // Dynamic additions
        for (Path chapter : chapters) {
            Button chapterButton = createChapterButton(primaryWindow, chapter, root, selectedbook, previouScene, currentChapter);
            currentChapter++;
            chapterContainer.getChildren().add(chapterButton);
        }

        // functionality
        backButton.setOnAction(e -> {
            primaryWindow.setScene(previouScene);
        });
        
        


        // formatting content
        VBox contentBox = new VBox(15);
        contentBox.setAlignment(Pos.CENTER);
        contentBox.setPadding(new Insets(20));
        contentBox.getStyleClass().add("page-card");
        contentBox.setMaxWidth(780);

        ScrollPane chapterScroll = new ScrollPane(chapterContainer);
        chapterScroll.setFitToWidth(true);
        chapterScroll.setMaxHeight(540);
        chapterScroll.getStyleClass().add("library-scroll");
        contentBox.getChildren().addAll(
            header,
            chapterCountDisplay,
            chapterScroll
        );

        // positioning / adding to root
        root.setCenter(contentBox);
        root.setBottom(backButton);
        BorderPane.setMargin(backButton, new Insets(12, 24, 20, 24));

        //view
        Scene scene = new Scene(root, 1280, 800);
        CozyTheme.apply(scene);
        return scene;
    }

    private @NonNull Button createChapterButton(Stage primaryWindow, Path chapter, BorderPane root, Book selectedbook, Scene mainScene, int currentChapter) {
        Button chapterButton = new Button(chapter.getFileName().toString());
        chapterButton.getStyleClass().add("chapter-button");

        // DISABLE BUTTON FEATURE
        // if(unlockedChapters[counter] != 1) {
        //     chapterButton.setDisable(true);
        // }

        chapterButton.setOnAction(e -> {
            ReadingView readingmode = new ReadingView();
            primaryWindow.setScene(
                readingmode.getScene(primaryWindow, root.getScene(), chapter, chapterCount, selectedbook, mainScene, currentChapter)
            );
        });
        return chapterButton;
    }

    public static List<Path> getChapterPaths(Book selectedBook) throws java.io.IOException {
        try (Stream<Path> files = Files.list(selectedBook.getBookFolder())) {
            return files
                    .filter(Files::isRegularFile)
                    .filter(file -> file.getFileName().toString().contains("Chapter"))
                    .sorted()
                    .toList();
        }
    }
}
