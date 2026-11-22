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
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;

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
        root.getStyleClass().add("cozy-root");
        Button menuButton = new Button("Menu");
        menuButton.getStyleClass().add("secondary-button");
        Text title = new Text("Library");
        title.getStyleClass().add("section-title");
        FlowPane booksPane = new FlowPane();
        booksPane.setHgap(20);
        booksPane.setVgap(20);
        booksPane.setPadding(new javafx.geometry.Insets(20));
        booksPane.setAlignment(Pos.TOP_LEFT);

        for (Book currentBook : bookIntake.books) {

            String coverResource = getCoverResource(currentBook);
            Image coverImage = new Image(
                    coverResource,
                    180,
                    260,
                    true,
                    true);
            ImageView cover = new ImageView(coverImage);
            cover.setFitWidth(180);
            cover.setFitHeight(260);
            cover.setPreserveRatio(true);

            Button bookButton = new Button(currentBook.getTitle());
            bookButton.getStyleClass().add("book-title");
            bookButton.setWrapText(true);
            bookButton.setMaxWidth(200);
            bookButton.setMinHeight(52);

            Text author = new Text(currentBook.getAuthor());
            author.getStyleClass().add("book-author");

            //Vertical Column for Books
            VBox bookCard = new VBox(10);
            bookCard.setAlignment(Pos.CENTER);
            bookCard.getStyleClass().add("book-card");

            bookCard.getChildren().addAll(cover, bookButton, author);
            booksPane.getChildren().add(bookCard);

            bookButton.setOnAction(e -> {
                chapterSelect chapterSelect = new chapterSelect();
                primaryWindow.setScene(
                        chapterSelect.getScene(primaryWindow, root.getScene(), currentBook)
                );
            });
            
        }

        ScrollPane scrollPane = new ScrollPane(booksPane);
        scrollPane.setFitToWidth(true);
        scrollPane.getStyleClass().add("library-scroll");
        Region headerSpacer = new Region();
        HBox.setHgrow(headerSpacer, Priority.ALWAYS);
        HBox topSection = new HBox(20, title, menuButton, headerSpacer,
                new GardenIllustration(250, 174));
        topSection.setAlignment(Pos.CENTER_LEFT);
        topSection.setPadding(new javafx.geometry.Insets(12, 28, 12, 28));
        topSection.getStyleClass().add("top-bar");
        root.setTop(topSection);
        root.setCenter(new StackPane(new BookshelfDecoration(0.2), scrollPane));

        menuButton.setOnAction(e -> primaryWindow.setScene(menuScene));

        Scene scene = new Scene(root, 1280, 800);
        CozyTheme.apply(scene);
        return scene;
    }

    private String getCoverResource(Book book) {
        String title = book.getTitle().toLowerCase();
        if (title.contains("study in scarlet")) {
            return Library.class.getResource("/study-in-scarlet-cover.png").toExternalForm();
        }
        if (title.contains("christmas carol")) {
            return Library.class.getResource("/christmas-carol-cover.png").toExternalForm();
        }
        return book.getCoverURL();
    }
}
