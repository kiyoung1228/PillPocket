package pillpocket.component;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.Priority;
import pillpocket.domain.ScheduleStatus;

public class ScheduleCard {

    private ScheduleStatus schedule;

    public ScheduleCard(ScheduleStatus schedule) {
        this.schedule = schedule;
    }

    public HBox create() {

        HBox box = new HBox(10);
        box.setAlignment(Pos.CENTER_LEFT);
        box.setPadding(new Insets(10));

        box.setStyle(
                "-fx-background-color: #F9FAFB;" +
                        "-fx-background-radius: 12;"
        );

        Label name = new Label(schedule.getSupplementName());
        name.setStyle(
                "-fx-font-size: 14px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-text-fill: #222222;"
        );

        Label time = new Label(schedule.getIntakeTime().getDisplayName());
        time.setStyle(
                "-fx-font-size: 12px;" +
                        "-fx-text-fill: #666666;"
        );

        Region spacer = new Region();
        HBox.setHgrow(spacer, Priority.ALWAYS);

        Label status = new Label(schedule.getStatusMessage());
        status.setStyle(
                "-fx-font-size: 12px;" +
                        "-fx-text-fill: #7C3AED;" +
                        "-fx-font-weight: bold;"
        );

        box.getChildren().addAll(name, time, spacer, status);

        return box;
    }
}