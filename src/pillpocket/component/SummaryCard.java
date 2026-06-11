package pillpocket.component;

import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class SummaryCard {

    private String title;
    private int count;
    private String color;

    public SummaryCard(
            String title,
            int count,
            String color
    ) {
        this.title = title;
        this.count = count;
        this.color = color;
    }

    public VBox create() {

        VBox card =
                new VBox(8);

        card.setPadding(
                new Insets(18)
        );

        card.setPrefWidth(150);

        card.setStyle(
                "-fx-background-color: white;"
                        + "-fx-background-radius: 18;"
                        + "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.08), 12, 0, 0, 4);"
        );

        Label titleLabel =
                new Label(title);

        titleLabel.setStyle(
                "-fx-font-size: 13px;"
                        + "-fx-text-fill: #777777;"
        );

        Label countLabel =
                new Label(String.valueOf(count));

        countLabel.setStyle(
                "-fx-font-size: 28px;"
                        + "-fx-font-weight: bold;"
                        + "-fx-text-fill: "
                        + color
                        + ";"
        );

        card.getChildren().addAll(
                titleLabel,
                countLabel
        );

        return card;
    }
}