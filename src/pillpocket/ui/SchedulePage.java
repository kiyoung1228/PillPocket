package pillpocket.ui;

import javafx.geometry.Insets;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import pillpocket.component.ScheduleCheckCard;
import pillpocket.controller.DashboardController;
import pillpocket.domain.ScheduleStatus;

public class SchedulePage {

    private DashboardController controller;
    private VBox list;

    public SchedulePage(DashboardController controller) {
        this.controller = controller;
    }

    public VBox create() {

        VBox root = new VBox(18);
        root.setPadding(new Insets(28));

        Label title = new Label("오늘 복용 체크");
        title.setStyle(
                "-fx-font-size: 26px;"
                        + "-fx-font-weight: bold;"
                        + "-fx-text-fill: #222222;"
        );

        Label subtitle =
                new Label(
                        "복용 시간별로 영양제 복용 여부를 체크합니다."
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

        list.getChildren().clear();

        for (ScheduleStatus schedule : controller.getSchedules()) {

            ScheduleCheckCard card =
                    new ScheduleCheckCard(
                            schedule,

                            () -> {
                                boolean success =
                                        controller.takeSupplementToday(
                                                schedule.getSupplementName(),
                                                schedule.getIntakeTime()
                                        );

                                if (success) {
                                    showAlert(
                                            "복용 완료",
                                            schedule.getSupplementName()
                                                    + " "
                                                    + schedule.getIntakeTime().getDisplayName()
                                                    + " 복용이 체크되었습니다."
                                    );
                                } else {
                                    showAlert(
                                            "알림",
                                            "이미 체크된 복용 시간입니다."
                                    );
                                }

                                refreshList();
                            },

                            () -> {
                                boolean success =
                                        controller.cancelSupplementToday(
                                                schedule.getSupplementName(),
                                                schedule.getIntakeTime()
                                        );

                                if (success) {
                                    showAlert(
                                            "복용 취소",
                                            schedule.getSupplementName()
                                                    + " "
                                                    + schedule.getIntakeTime().getDisplayName()
                                                    + " 복용 체크가 취소되었습니다."
                                    );
                                } else {
                                    showAlert(
                                            "알림",
                                            "해당 복용 시간의 기록이 없습니다."
                                    );
                                }

                                refreshList();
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