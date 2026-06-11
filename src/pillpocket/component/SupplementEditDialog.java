package pillpocket.component;

import javafx.geometry.Insets;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import pillpocket.domain.IntakeTime;
import pillpocket.domain.Supplement;

import java.util.ArrayList;
import java.util.List;

public class SupplementEditDialog {

    private Supplement supplement;

    public SupplementEditDialog(Supplement supplement) {
        this.supplement = supplement;
    }

    public EditResult showDialog() {
        Dialog<EditResult> dialog = new Dialog<>();
        dialog.setTitle("영양제 수정");

        ButtonType saveButtonType =
                new ButtonType(
                        "저장",
                        ButtonBar.ButtonData.OK_DONE
                );

        dialog.getDialogPane()
                .getButtonTypes()
                .addAll(
                        saveButtonType,
                        ButtonType.CANCEL
                );

        GridPane grid = new GridPane();
        grid.setHgap(14);
        grid.setVgap(14);
        grid.setPadding(new Insets(20));

        TextField totalField =
                new TextField(
                        String.valueOf(supplement.getTotalPills())
                );

        TextField remainField =
                new TextField(
                        String.valueOf(supplement.getRemainingPills())
                );

        VBox timeBox = new VBox(8);

        List<CheckBox> timeChecks = new ArrayList<>();

        for (IntakeTime time : IntakeTime.values()) {
            CheckBox checkBox = new CheckBox(time.getDisplayName());
            checkBox.setUserData(time);
            checkBox.setSelected(supplement.getIntakeTimes().contains(time));

            timeChecks.add(checkBox);
            timeBox.getChildren().add(checkBox);
        }

        grid.add(new Label("총 수량"), 0, 0);
        grid.add(totalField, 1, 0);

        grid.add(new Label("남은 수량"), 0, 1);
        grid.add(remainField, 1, 1);

        grid.add(new Label("복용 시간"), 0, 2);
        grid.add(timeBox, 1, 2);

        dialog.getDialogPane().setContent(grid);

        dialog.setResultConverter(buttonType -> {
            if (buttonType == saveButtonType) {
                List<IntakeTime> selectedTimes = new ArrayList<>();

                for (CheckBox checkBox : timeChecks) {
                    if (checkBox.isSelected()) {
                        selectedTimes.add((IntakeTime) checkBox.getUserData());
                    }
                }

                return new EditResult(
                        Integer.parseInt(totalField.getText().trim()),
                        Integer.parseInt(remainField.getText().trim()),
                        selectedTimes
                );
            }

            return null;
        });

        return dialog.showAndWait().orElse(null);
    }

    public static class EditResult {

        private int totalPills;
        private int remainingPills;
        private List<IntakeTime> intakeTimes;

        public EditResult(
                int totalPills,
                int remainingPills,
                List<IntakeTime> intakeTimes
        ) {
            this.totalPills = totalPills;
            this.remainingPills = remainingPills;
            this.intakeTimes = intakeTimes;
        }

        public int getTotalPills() {
            return totalPills;
        }

        public int getRemainingPills() {
            return remainingPills;
        }

        public List<IntakeTime> getIntakeTimes() {
            return intakeTimes;
        }
    }
}