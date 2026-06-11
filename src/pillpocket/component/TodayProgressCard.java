package pillpocket.component;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

public class TodayProgressCard {

    private double progress;

    public TodayProgressCard(double progress) {
        this.progress = progress;
    }

    public VBox create() {

        VBox card = new VBox(18);

        card.setPadding(new Insets(24));
        card.setAlignment(Pos.CENTER);
        card.setPrefWidth(260);

        card.setStyle(
                "-fx-background-color: white;"
                        + "-fx-background-radius: 22;"
                        + "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.08), 15, 0, 0, 4);"
        );

        Label title = new Label("오늘 복용률");

        title.setStyle(
                "-fx-font-size: 20px;"
                        + "-fx-font-weight: bold;"
                        + "-fx-text-fill: #222222;"
        );

        StackPane chart = createCircleChart();

        Label desc = new Label(getDescription());

        desc.setStyle(
                "-fx-font-size: 13px;"
                        + "-fx-text-fill: #666666;"
        );

        card.getChildren().addAll(
                title,
                chart,
                desc
        );

        return card;
    }

    private StackPane createCircleChart() {

        StackPane pane = new StackPane();

        Circle background = new Circle(58);
        background.setFill(Color.TRANSPARENT);
        background.setStroke(Color.web("#E5E7EB"));
        background.setStrokeWidth(12);

        Circle progressCircle = new Circle(58);
        progressCircle.setFill(Color.TRANSPARENT);
        progressCircle.setStroke(Color.web("#7C3AED"));
        progressCircle.setStrokeWidth(12);
        progressCircle.setRotate(-90);

        double circumference = 364.0;

        progressCircle.getStrokeDashArray().addAll(
                circumference,
                circumference
        );

        double progressLength = progress * circumference;

        progressCircle.setStrokeDashOffset(
                circumference - progressLength
        );

        Label percentLabel = new Label(
                (int) (progress * 100) + "%"
        );

        percentLabel.setStyle(
                "-fx-font-size: 28px;"
                        + "-fx-font-weight: bold;"
                        + "-fx-text-fill: #222222;"
        );

        pane.getChildren().addAll(
                background,
                progressCircle,
                percentLabel
        );

        return pane;
    }

    private String getDescription() {

        int percent = (int) (progress * 100);

        if (percent == 100) {
            return "오늘 복용을 모두 완료했어요.";
        }

        if (percent >= 70) {
            return "거의 다 복용했어요.";
        }

        if (percent >= 30) {
            return "조금 더 챙겨 먹어야 해요.";
        }

        return "아직 복용 전이에요.";
    }
}