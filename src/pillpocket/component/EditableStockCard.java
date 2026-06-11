package pillpocket.component;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.*;
import pillpocket.domain.StockStatus;

public class EditableStockCard {

    private StockStatus status;
    private StockUpdateHandler updateHandler;

    public EditableStockCard(
            StockStatus status,
            StockUpdateHandler updateHandler
    ) {
        this.status = status;
        this.updateHandler = updateHandler;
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

        Label name = new Label(status.getSupplementName());
        name.setStyle(
                "-fx-font-size: 18px;"
                        + "-fx-font-weight: bold;"
                        + "-fx-text-fill: #222222;"
        );

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label daysBadge = new Label(status.getDaysLeft() + "일 남음");
        daysBadge.setStyle(
                "-fx-background-color: "
                        + getBadgeColor()
                        + ";"
                        + "-fx-background-radius: 999;"
                        + "-fx-padding: 5 12 5 12;"
                        + "-fx-text-fill: white;"
                        + "-fx-font-size: 12px;"
                        + "-fx-font-weight: bold;"
        );

        top.getChildren().addAll(
                name,
                spacer,
                daysBadge
        );

        Label info = new Label(
                "하루 복용량 "
                        + status.getDailyPills()
                        + "알 / 예상 소진일 "
                        + status.getExpectedEmptyDate()
        );

        info.setStyle(
                "-fx-font-size: 13px;"
                        + "-fx-text-fill: #666666;"
        );

        HBox editBox = new HBox(10);
        editBox.setAlignment(Pos.CENTER_LEFT);

        Label remainLabel = new Label("남은 수량");
        remainLabel.setStyle(
                "-fx-font-size: 13px;"
                        + "-fx-font-weight: bold;"
                        + "-fx-text-fill: #333333;"
        );

        TextField remainingField = new TextField(
                String.valueOf(status.getRemainingPills())
        );
        remainingField.setPrefWidth(90);

        Label pillLabel = new Label("알");
        pillLabel.setStyle(
                "-fx-font-size: 13px;"
                        + "-fx-text-fill: #666666;"
        );

        Button updateButton = new Button("수정");
        updateButton.setPrefWidth(70);

        updateButton.setStyle(
                "-fx-background-color: #7C3AED;"
                        + "-fx-background-radius: 10;"
                        + "-fx-text-fill: white;"
                        + "-fx-font-size: 12px;"
                        + "-fx-font-weight: bold;"
        );

        updateButton.setOnAction(event -> {
            int value = Integer.parseInt(
                    remainingField.getText().trim()
            );

            if (updateHandler != null) {
                updateHandler.update(
                        status.getSupplementName(),
                        value
                );
            }
        });

        editBox.getChildren().addAll(
                remainLabel,
                remainingField,
                pillLabel,
                updateButton
        );

        Label reorder = new Label(
                status.isNeedReorder()
                        ? "재구매가 필요합니다."
                        : "재고가 충분합니다."
        );

        reorder.setStyle(
                "-fx-font-size: 13px;"
                        + "-fx-font-weight: bold;"
                        + "-fx-text-fill: "
                        + getTextColor()
                        + ";"
        );

        card.getChildren().addAll(
                top,
                info,
                editBox,
                reorder
        );

        return card;
    }

    private String getBadgeColor() {
        if (status.getDaysLeft() <= 7) {
            return "#EF4444";
        }

        return "#22C55E";
    }

    private String getTextColor() {
        if (status.isNeedReorder()) {
            return "#EF4444";
        }

        return "#22C55E";
    }

    public interface StockUpdateHandler {
        void update(String supplementName, int remainingPills);
    }
}