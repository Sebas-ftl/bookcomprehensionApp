package org.example;

import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;

public final class BookshelfDecoration extends Pane {
    private final Canvas canvas = new Canvas();

    public BookshelfDecoration() {
        this(0.13);
    }

    public BookshelfDecoration(double opacity) {
        getChildren().add(canvas);
        setMouseTransparent(true);
        setOpacity(opacity);
        canvas.widthProperty().bind(widthProperty());
        canvas.heightProperty().bind(heightProperty());
        canvas.widthProperty().addListener((observable, oldValue, newValue) -> draw());
        canvas.heightProperty().addListener((observable, oldValue, newValue) -> draw());
    }

    private void draw() {
        double width = canvas.getWidth();
        double height = canvas.getHeight();
        if (width <= 0 || height <= 0) {
            return;
        }

        GraphicsContext graphics = canvas.getGraphicsContext2D();
        graphics.clearRect(0, 0, width, height);
        graphics.setFill(Color.web("#9a6a4f"));

        double[] shelfY = {height * 0.28, height * 0.57, height * 0.86};
        for (double y : shelfY) {
            double left = width * 0.045;
            double shelfWidth = width * 0.91;
            graphics.setFill(Color.web("#8b634b"));
            graphics.fillRoundRect(left, y, shelfWidth, 10, 5, 5);
            drawBooks(graphics, left + 18, y - 74, shelfWidth - 36, 67);
        }
    }

    private void drawBooks(GraphicsContext graphics, double x, double y, double width, double maxHeight) {
        Color[] colors = {
                Color.web("#b68176"),
                Color.web("#8f9b78"),
                Color.web("#c3a36f"),
                Color.web("#9c806d"),
                Color.web("#d1aa9c"),
                Color.web("#78856b")
        };
        double bookWidth = 27;
        double gap = 7;
        int bookCount = Math.max(1, (int) (width / (bookWidth + gap)));

        for (int i = 0; i < bookCount; i++) {
            double bookHeight = maxHeight * (0.62 + ((i * 17) % 31) / 100.0);
            double bookX = x + i * (bookWidth + gap);
            double bookY = y + maxHeight - bookHeight;
            graphics.setFill(colors[i % colors.length]);
            graphics.fillRoundRect(bookX, bookY, bookWidth, bookHeight, 5, 5);
            graphics.setFill(Color.web("#fffaf0"));
            graphics.fillRect(bookX + 5, bookY + 10, 2, bookHeight - 20);
            graphics.fillRect(bookX + 10, bookY + 10, bookWidth - 15, 2);
        }
    }
}
