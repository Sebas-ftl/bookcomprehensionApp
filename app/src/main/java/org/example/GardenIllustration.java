package org.example;

import javafx.animation.TranslateTransition;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.util.Duration;

public final class GardenIllustration extends Pane {
    public GardenIllustration() {
        this(220, 152, true);
    }

    public GardenIllustration(double width, double height) {
        this(width, height, false);
    }

    private GardenIllustration(double width, double height, boolean animate) {
        var imageUrl = GardenIllustration.class.getResource("/worm-detective.png");
        if (imageUrl == null) {
            throw new IllegalStateException("Missing worm illustration: /worm-detective.png");
        }

        ImageView image = new ImageView(new Image(imageUrl.toExternalForm()));
        image.setFitWidth(width);
        image.setFitHeight(height);
        image.setPreserveRatio(true);
        image.setSmooth(true);

        DropShadow shadow = new DropShadow();
        shadow.setColor(Color.rgb(74, 53, 40, 0.18));
        shadow.setRadius(10);
        shadow.setOffsetY(3);
        image.setEffect(shadow);

        getChildren().add(image);
        setMinSize(width, height);
        setPrefSize(width, height);
        setMaxSize(width, height);

        if (animate) {
            TranslateTransition movement = new TranslateTransition(Duration.seconds(2.4), image);
            movement.setFromY(-2);
            movement.setToY(2);
            movement.setAutoReverse(true);
            movement.setCycleCount(TranslateTransition.INDEFINITE);
            movement.play();
        }
    }
}
