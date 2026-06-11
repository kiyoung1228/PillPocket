package pillpocket.component;

import javafx.geometry.Pos;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Region;
import javafx.scene.layout.StackPane;
import pillpocket.domain.AnalysisResult;

public class NutrientBar {

    private AnalysisResult result;

    public NutrientBar(AnalysisResult result) {
        this.result = result;
    }

    public StackPane create() {

        StackPane wrapper = new StackPane();
        wrapper.setPrefHeight(14);
        wrapper.setMaxHeight(14);

        Pane background = new Pane();
        background.setPrefHeight(14);
        background.setMaxHeight(14);

        background.setStyle(
                "-fx-background-color: #E5E7EB;"
                        + "-fx-background-radius: 999;"
        );

        Region progress = new Region();
        progress.setPrefHeight(14);
        progress.setMaxHeight(14);

        progress.setStyle(
                "-fx-background-color: "
                        + getColor()
                        + ";"
                        + "-fx-background-radius: 999;"
        );

        progress.prefWidthProperty().bind(
                background.widthProperty()
                        .multiply(getDisplayRate() / 100.0)
        );

        background.getChildren().add(progress);
        wrapper.getChildren().add(background);

        StackPane.setAlignment(background, Pos.CENTER_LEFT);

        return wrapper;
    }

    private double getDisplayRate() {

        double recommendedRate = result.getRecommendedRate();

        if (result.getStatus().equals("부족")) {
            double rate = recommendedRate * 0.5;

            if (rate < 5) {
                return 5;
            }

            if (rate > 45) {
                return 45;
            }

            return rate;
        }

        if (result.getStatus().equals("적정")) {
            double rate = 50 + (recommendedRate - 100) * 0.15;

            if (rate < 50) {
                return 50;
            }

            if (rate > 80) {
                return 80;
            }

            return rate;
        }

        if (result.getStatus().equals("과다")) {
            return 100;
        }

        return 50;
    }

    private String getColor() {

        if (result.getStatus().equals("부족")) {
            return "#3B82F6";
        }

        if (result.getStatus().equals("과다")) {
            return "#EF4444";
        }

        return "#22C55E";
    }
}