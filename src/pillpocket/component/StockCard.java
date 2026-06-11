package pillpocket.component;

import javafx.geometry.Insets;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import pillpocket.domain.StockStatus;

public class StockCard {

    private StockStatus status;

    public StockCard(StockStatus status) {
        this.status = status;
    }

    public VBox create() {

        VBox box = new VBox(6);
        box.setPadding(new Insets(10));

        box.setStyle(
                "-fx-background-color: #F9FAFB;" +
                        "-fx-background-radius: 12;"
        );

        Label name = new Label(status.getSupplementName());
        name.setStyle(
                "-fx-font-size: 14px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: #222222;"
        );

        Label info = new Label(
                "남은 수량 "
                        + status.getRemainingPills()
                        + "알 / 하루 "
                        + status.getDailyPills()
                        + "알"
        );

        info.setStyle(
                "-fx-font-size: 12px;" +
                        "-fx-text-fill: #666666;"
        );

        Label date = new Label(
                "예상 소진일 : "
                        + status.getExpectedEmptyDate()
        );

        date.setStyle(
                "-fx-font-size: 12px;" +
                        "-fx-text-fill: #666666;"
        );

        Label days = new Label(
                "남은 일수 : "
                        + status.getDaysLeft()
                        + "일"
        );

        days.setStyle(
                "-fx-font-size: 12px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: "
                        + getColor()
                        + ";"
        );

        box.getChildren().addAll(
                name,
                info,
                date,
                days
        );

        return box;
    }

    private String getColor() {
        if (status.getDaysLeft() <= 7) {
            return "#EF4444";
        }

        return "#22C55E";
    }
}