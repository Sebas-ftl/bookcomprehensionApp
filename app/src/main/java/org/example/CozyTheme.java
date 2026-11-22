package org.example;

import javafx.scene.Scene;
import javafx.scene.control.Dialog;

public final class CozyTheme {
    private CozyTheme() {
    }

    public static void apply(Scene scene) {
        scene.getStylesheets().add(stylesheetUrl());
    }

    public static void apply(Dialog<?> dialog) {
        dialog.getDialogPane().getStylesheets().add(stylesheetUrl());
        dialog.getDialogPane().getStyleClass().add("cozy-dialog");
    }

    private static String stylesheetUrl() {
        var stylesheet = CozyTheme.class.getResource("/cozy-reading.css");
        if (stylesheet == null) {
            throw new IllegalStateException("Missing Cozy Reads stylesheet: /cozy-reading.css");
        }
        return stylesheet.toExternalForm();
    }
}
