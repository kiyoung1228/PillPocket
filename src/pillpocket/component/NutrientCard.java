package pillpocket.component;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import pillpocket.domain.AnalysisResult;

public class NutrientCard {

    private AnalysisResult result;

    public NutrientCard(
            AnalysisResult result
    ) {
        this.result = result;
    }

    public VBox create() {

        VBox card =
                new VBox(12);

        card.setPadding(
                new Insets(18)
        );

        card.setStyle(
                "-fx-background-color: white;"
                        + "-fx-background-radius: 18;"
                        + "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.07), 12, 0, 0, 3);"
        );

        HBox top =
                new HBox();

        top.setAlignment(
                Pos.CENTER_LEFT
        );

        Label name =
                new Label(
                        result.getNutrientName()
                );

        name.setStyle(
                "-fx-font-size: 18px;"
                        + "-fx-font-weight: bold;"
                        + "-fx-text-fill: #222222;"
        );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Label badge =
                new StatusBadge(
                        result.getStatus()
                ).create();

        top.getChildren().addAll(
                name,
                spacer,
                badge
        );

        Label amount =
                new Label(
                        "총 섭취량 "
                                + format(result.getTotalAmount())
                                + result.getUnit()
                                + " / 권장량 "
                                + format(result.getRecommendedAmount())
                                + result.getUnit()
                                + " / 상한량 "
                                + formatUpperLimit()
                );

        amount.setStyle(
                "-fx-font-size: 13px;"
                        + "-fx-text-fill: #666666;"
        );

        StackPane bar =
                new NutrientBar(
                        result
                ).create();

        Label percent =
                new Label(
                        "권장량 대비 "
                                + String.format(
                                "%.1f",
                                result.getRecommendedRate()
                        )
                                + "%"
                );

        percent.setStyle(
                "-fx-font-size: 12px;"
                        + "-fx-text-fill: #888888;"
        );

        card.getChildren().addAll(
                top,
                amount,
                bar,
                percent
        );

        return card;
    }

    private String format(double value) {

        if (value == (int) value) {
            return String.valueOf((int) value);
        }

        return String.format(
                "%.1f",
                value
        );
    }

    private String formatUpperLimit() {

        if (result.getUpperLimit() == -1) {
            return "없음";
        }

        return format(
                result.getUpperLimit()
        ) + result.getUnit();
    }
}