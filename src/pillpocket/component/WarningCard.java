package pillpocket.component;

import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import pillpocket.domain.WarningMessage;

public class WarningCard {

    private WarningMessage warning;

    public WarningCard(WarningMessage warning) {
        this.warning = warning;
    }

    public VBox create() {

        VBox box = new VBox(6);
        box.setPadding(new Insets(10));

        box.setStyle(
                "-fx-background-color: "
                        + getBackgroundColor()
                        + ";" +
                        "-fx-background-radius: 12;"
        );

        Label level = new Label(warning.getLevel());
        level.setStyle(
                "-fx-font-size: 12px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: "
                        + getTextColor()
                        + ";"
        );

        Label message = new Label(warning.getMessage());
        message.setWrapText(true);
        message.setStyle(
                "-fx-font-size: 13px;" +
                        "-fx-text-fill: #333333;"
        );

        box.getChildren().addAll(level, message);

        return box;
    }

    private String getBackgroundColor() {
        if (warning.getLevel().equals("HIGH")) {
            return "#FEE2E2";
        }

        if (warning.getLevel().equals("LOW")) {
            return "#DBEAFE";
        }

        return "#F3F4F6";
    }

    private String getTextColor() {
        if (warning.getLevel().equals("HIGH")) {
            return "#EF4444";
        }

        if (warning.getLevel().equals("LOW")) {
            return "#3B82F6";
        }

        return "#555555";
    }
}