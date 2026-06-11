package pillpocket.component;

import javafx.scene.control.Button;

public class FilterButton {

    private String text;
    private boolean selected;

    public FilterButton(String text, boolean selected) {
        this.text = text;
        this.selected = selected;
    }

    public Button create() {

        Button button = new Button(text);

        button.setPrefHeight(38);
        button.setMinWidth(90);

        if (selected) {
            button.setStyle(
                    "-fx-background-color: #7C3AED;"
                            + "-fx-background-radius: 999;"
                            + "-fx-text-fill: white;"
                            + "-fx-font-size: 13px;"
                            + "-fx-font-weight: bold;"
            );
        } else {
            button.setStyle(
                    "-fx-background-color: white;"
                            + "-fx-background-radius: 999;"
                            + "-fx-text-fill: #666666;"
                            + "-fx-font-size: 13px;"
                            + "-fx-font-weight: bold;"
                            + "-fx-border-color: #E5E7EB;"
                            + "-fx-border-radius: 999;"
            );
        }

        return button;
    }
}