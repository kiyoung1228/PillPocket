package pillpocket.component;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Label;
import javafx.scene.layout.*;
import pillpocket.domain.ScheduleStatus;

public class ScheduleCheckCard {

    private ScheduleStatus schedule;
    private Runnable onChecked;
    private Runnable onUnchecked;

    public ScheduleCheckCard(
            ScheduleStatus schedule,
            Runnable onChecked,
            Runnable onUnchecked
    ) {
        this.schedule = schedule;
        this.onChecked = onChecked;
        this.onUnchecked = onUnchecked;
    }

    public HBox create() {

        HBox box = new HBox(14);
        box.setAlignment(Pos.CENTER_LEFT);
        box.setPadding(new Insets(16));

        box.setStyle(
                "-fx-background-color: white;"
                        + "-fx-background-radius: 18;"
                        + "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.07), 12, 0, 0, 3);"
        );

        CheckBox checkBox = new CheckBox();
        checkBox.setSelected(schedule.isTakenToday());

        VBox textBox = new VBox(4);

        Label name =
                new Label(schedule.getSupplementName());

        name.setStyle(
                "-fx-font-size: 16px;"
                        + "-fx-font-weight: bold;"
                        + "-fx-text-fill: #222222;"
        );

        Label time =
                new Label(
                        "복용 시간 : "
                                + schedule.getIntakeTime().getDisplayName()
                );

        time.setStyle(
                "-fx-font-size: 12px;"
                        + "-fx-text-fill: #666666;"
        );

        textBox.getChildren().addAll(
                name,
                time
        );

        Region spacer =
                new Region();

        HBox.setHgrow(
                spacer,
                Priority.ALWAYS
        );

        Label status =
                new Label(schedule.getStatusMessage());

        status.setStyle(
                "-fx-background-color: "
                        + getBackgroundColor()
                        + ";"
                        + "-fx-background-radius: 999;"
                        + "-fx-padding: 6 12 6 12;"
                        + "-fx-font-size: 12px;"
                        + "-fx-font-weight: bold;"
                        + "-fx-text-fill: "
                        + getTextColor()
                        + ";"
        );

        checkBox.setOnAction(event -> {

            if (checkBox.isSelected()) {

                if (onChecked != null) {
                    onChecked.run();
                }

            } else {

                if (onUnchecked != null) {
                    onUnchecked.run();
                }
            }
        });

        box.getChildren().addAll(
                checkBox,
                textBox,
                spacer,
                status
        );

        return box;
    }

    private String getBackgroundColor() {

        if (schedule.isTakenToday()) {
            return "#DCFCE7";
        }

        if (schedule.getStatusMessage().contains("지났")) {
            return "#FEE2E2";
        }

        return "#EDE9FE";
    }

    private String getTextColor() {

        if (schedule.isTakenToday()) {
            return "#16A34A";
        }

        if (schedule.getStatusMessage().contains("지났")) {
            return "#DC2626";
        }

        return "#7C3AED";
    }
}