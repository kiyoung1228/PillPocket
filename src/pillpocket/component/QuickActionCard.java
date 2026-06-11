package pillpocket.component;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;

public class QuickActionCard {

    private String text;
    private Runnable action;

    public QuickActionCard(
            String text,
            Runnable action
    ) {
        this.text = text;
        this.action = action;
    }

    public HBox create() {

        HBox box = new HBox();
        box.setAlignment(Pos.CENTER_LEFT);
        box.setPadding(new Insets(14));

        box.setStyle(
                "-fx-background-color: white;"
                        + "-fx-background-radius: 18;"
                        + "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.07), 12, 0, 0, 3);"
        );

        Button button = new Button(text);
        button.setPrefHeight(42);
        button.setPrefWidth(180);

        button.setStyle(
                "-fx-background-color: #7C3AED;"
                        + "-fx-background-radius: 12;"
                        + "-fx-text-fill: white;"
                        + "-fx-font-size: 14px;"
                        + "-fx-font-weight: bold;"
        );

        button.setOnAction(event -> {
            if (action != null) {
                action.run();
            }
        });

        box.getChildren().add(button);

        return box;
    }
}