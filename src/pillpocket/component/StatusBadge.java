package pillpocket.component;

import javafx.geometry.Insets;
import javafx.scene.control.Label;

public class StatusBadge {

    private String status;

    public StatusBadge(String status) {
        this.status = status;
    }

    public Label create() {

        Label badge =
                new Label(status);

        badge.setPadding(
                new Insets(5, 12, 5, 12)
        );

        badge.setStyle(
                "-fx-font-size: 12px;"
                        + "-fx-font-weight: bold;"
                        + "-fx-background-radius: 999;"
                        + "-fx-text-fill: white;"
                        + "-fx-background-color: "
                        + getColor()
                        + ";"
        );

        return badge;
    }

    private String getColor() {

        if (status.equals("부족")) {
            return "#3B82F6";
        }

        if (status.equals("과다")) {
            return "#EF4444";
        }

        return "#22C55E";
    }
}