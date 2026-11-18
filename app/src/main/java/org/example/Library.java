package org.example;

import javafx.application.*;
import javafx.geometry.Pos;
import javafx.scene.*;
import javafx.scene.control.Button;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.text.Text;
import javafx.stage.Stage;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.stream.Stream;
import javafx.scene.layout.VBox;
import javafx.scene.control.ScrollPane;

public class Library {
    Version0IO bookIntake = new Version0IO();

    public void initializeLibrary() {
        bookIntake.books.clear();
        Path path = Path.of("..","app", "data", "books" );
        if(!Files.exists(path)) {
            System.out.println("Directory does not exist: " + path);
            return;
        }
        if(!Files.isDirectory(path)) {
            System.out.println("The specified path is not a directory" + path);
            return;
        }
        try(Stream<Path> paths = Files.walk(path)) {
            paths.filter(Files::isRegularFile)
                    .forEach(bookFile ->
                            bookIntake.intakeBookInfo(bookFile.toFile())
                    );
        } catch (IOException e) {
            System.out.println("Unable to traverse Directory.");
            e.printStackTrace();
        }
    }

    public Scene getScene(Stage primaryWindow, Scene menuScene){
        BorderPane root = new BorderPane();
        Button menuButton = new Button("Menu");
        Text title = new Text("Library");
        FlowPane booksPane = new FlowPane();
        booksPane.setHgap(20);
        booksPane.setVgap(20);
        booksPane.setPadding(new javafx.geometry.Insets(20));
        root.getChildren().add(title);
        root.getChildren().add(menuButton);

        for (Book currentBook : bookIntake.books) {

            ImageView cover = new ImageView(new Image(currentBook.getCoverURL()));
            cover.setFitWidth(90);
            cover.setPreserveRatio(true);

            //Initialize Book Button
            Button bookButton = new Button(currentBook.getTitle());

            //Vertical Column for Books
            VBox bookCard = new VBox(10);

            bookCard.getChildren().addAll(cover, bookButton);
            booksPane.getChildren().add(bookCard);

            bookButton.setOnAction(e -> {
                chapterSelect chapterSelect = new chapterSelect();
                primaryWindow.setScene(
                        chapterSelect.getScene(primaryWindow, root.getScene(), currentBook)
                );
            });
            
            // Positioning
            ScrollPane scrollPane = new ScrollPane(booksPane);
            scrollPane.setFitToWidth(true);

            VBox topSection = new VBox(10);
            topSection.setPadding(new javafx.geometry.Insets(10));
            topSection.getChildren().addAll(title, menuButton);

            root.setTop(topSection);
            root.setCenter(scrollPane);

            // Buttons
            menuButton.setOnAction(e -> {
                primaryWindow.setScene(menuScene);
            });
        }

        return new Scene(root, 800, 600);
    }
}
