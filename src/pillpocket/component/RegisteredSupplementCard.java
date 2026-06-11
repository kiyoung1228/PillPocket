package pillpocket.component;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import pillpocket.domain.Nutrient;
import pillpocket.domain.Supplement;

public class RegisteredSupplementCard {

    private Supplement supplement;
    private Runnable onDelete;
    private Runnable onEdit;

    public RegisteredSupplementCard(
            Supplement supplement,
            Runnable onDelete,
            Runnable onEdit
    ) {
        this.supplement = supplement;
        this.onDelete = onDelete;
        this.onEdit = onEdit;
    }

    public VBox create() {
        VBox card = new VBox(12);
        card.setPadding(new Insets(18));

        card.setStyle(
                "-fx-background-color: white;"
                        + "-fx-background-radius: 18;"
                        + "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.07), 12, 0, 0, 3);"
        );

        HBox top = new HBox(10);
        top.setAlignment(Pos.CENTER_LEFT);

        Label name = new Label(supplement.getName());
        name.setStyle(
                "-fx-font-size: 18px;"
                        + "-fx-font-weight: bold;"
                        + "-fx-text-fill: #222222;"
        );

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Button editButton = new Button("수정");
        editButton.setStyle(
                "-fx-background-color: #7C3AED;"
                        + "-fx-background-radius: 10;"
                        + "-fx-text-fill: white;"
                        + "-fx-font-size: 12px;"
                        + "-fx-font-weight: bold;"
        );

        editButton.setOnAction(event -> {
            if (onEdit != null) {
                onEdit.run();
            }
        });

        Button deleteButton = new Button("삭제");
        deleteButton.setStyle(
                "-fx-background-color: #EF4444;"
                        + "-fx-background-radius: 10;"
                        + "-fx-text-fill: white;"
                        + "-fx-font-size: 12px;"
                        + "-fx-font-weight: bold;"
        );

        deleteButton.setOnAction(event -> {
            if (onDelete != null) {
                onDelete.run();
            }
        });

        top.getChildren().addAll(
                name,
                spacer,
                editButton,
                deleteButton
        );

        Label info =
                new Label(
                        supplement.getIntakeTimeDisplayText()
                                + " / "
                                + supplement.getPillsPerTime()
                                + "알 × 하루 "
                                + supplement.getTimesPerDay()
                                + "회"
                );

        info.setStyle(
                "-fx-font-size: 13px;"
                        + "-fx-text-fill: #666666;"
        );

        Label stock =
                new Label(
                        "남은 수량 "
                                + supplement.getRemainingPills()
                                + "알 / 총 "
                                + supplement.getTotalPills()
                                + "알"
                );

        stock.setStyle(
                "-fx-font-size: 13px;"
                        + "-fx-text-fill: #666666;"
        );

        FlowPane nutrients = new FlowPane();
        nutrients.setHgap(8);
        nutrients.setVgap(8);

        for (Nutrient nutrient : supplement.getNutrients()) {
            Label tag =
                    new Label(
                            nutrient.getName()
                                    + " "
                                    + format(nutrient.getAmount())
                                    + nutrient.getUnit()
                    );

            tag.setStyle(
                    "-fx-background-color: #F3F4F6;"
                            + "-fx-background-radius: 999;"
                            + "-fx-padding: 6 10 6 10;"
                            + "-fx-font-size: 12px;"
                            + "-fx-text-fill: #444444;"
            );

            nutrients.getChildren().add(tag);
        }

        card.getChildren().addAll(
                top,
                info,
                stock,
                nutrients
        );

        return card;
    }

    private String format(double value) {
        if (value == (int) value) {
            return String.valueOf((int) value);
        }

        return String.format("%.1f", value);
    }
}