package org.example;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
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

        //  Book Loading
        List<Path> chapters = new ArrayList<>();

        Path bookFolder = selectedbook.getBookFolder();
        try (Stream<Path> files = Files.list(bookFolder)) {
            chapters = files
                .filter(Files::isRegularFile)
                .filter(f -> f.getFileName().toString().contains("Chapter"))
                .sorted()
                .toList();
        } catch (Exception e) {
            System.out.println("Error Reading files in book path");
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
        Text chapterCountDisplay = new Text("Chapter Count: "+ chapterCount);
        VBox chapterContainer = new VBox(5);
        chapterContainer.setAlignment(Pos.CENTER);
        Button backButton = new Button("Back");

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
        contentBox.getChildren().addAll(
            header,
            chapterCountDisplay,
            chapterContainer
        );

        // positioning / adding to root
        root.setCenter(contentBox);
        root.setBottom(backButton);

        //view
        Scene scene = new Scene(root, 800, 600);
        return scene;
    }

    private @NonNull Button createChapterButton(Stage primaryWindow, Path chapter, BorderPane root, Book selectedbook, Scene mainScene, int currentChapter) {
        Button chapterButton = new Button(chapter.getFileName().toString());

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
}
