package pillpocket.ui;

import javafx.geometry.Insets;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import pillpocket.component.EditableStockCard;
import pillpocket.controller.DashboardController;
import pillpocket.domain.StockStatus;

public class StockPage {

    private DashboardController controller;
    private VBox list;

    public StockPage(DashboardController controller) {
        this.controller = controller;
    }

    public VBox create() {

        VBox root = new VBox(18);
        root.setPadding(new Insets(28));

        Label title = new Label("재고 관리");
        title.setStyle(
                "-fx-font-size: 26px;"
                        + "-fx-font-weight: bold;"
                        + "-fx-text-fill: #222222;"
        );

        Label subtitle = new Label(
                "남은 수량, 예상 소진일, 재구매 필요 여부를 확인하고 수정합니다."
        );
        subtitle.setStyle(
                "-fx-font-size: 13px;"
                        + "-fx-text-fill: #777777;"
        );

        list = new VBox(12);
        refreshList();

        root.getChildren().addAll(
                title,
                subtitle,
                list
        );

        return root;
    }

    private void refreshList() {

        if (list == null) {
            return;
        }

        list.getChildren().clear();

        for (StockStatus status :
                controller.getStockStatuses()) {

            EditableStockCard card =
                    new EditableStockCard(
                            status,
                            (supplementName, remainingPills) -> {
                                try {
                                    controller.updateRemainingPills(
                                            supplementName,
                                            remainingPills
                                    );

                                    showAlert(
                                            "수정 완료",
                                            "남은 수량이 수정되었습니다."
                                    );

                                    refreshList();

                                } catch (Exception e) {
                                    showAlert(
                                            "입력 오류",
                                            e.getMessage()
                                    );
                                }
                            }
                    );

            list.getChildren().add(
                    card.create()
            );
        }
    }

    private void showAlert(
            String title,
            String message
    ) {
        Alert alert =
                new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}