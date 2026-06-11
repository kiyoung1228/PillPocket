package pillpocket.ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import pillpocket.component.RegisteredSupplementCard;
import pillpocket.component.SupplementEditDialog;
import pillpocket.controller.DashboardController;
import pillpocket.domain.IntakeTime;
import pillpocket.domain.Supplement;
import pillpocket.dto.NutrientInput;
import pillpocket.dto.SupplementCreateRequest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
public class SupplementRegisterPage {

    private DashboardController controller;
    private Runnable onSaved;

    private TextField nameField;
    private TextField pillsPerTimeField;
    private TextField totalPillsField;

    private Map<IntakeTime, CheckBox> intakeTimeCheckBoxes = new HashMap<>();

    private TextField nutrientSearchField;
    private VBox nutrientInputBox;
    private VBox registeredListBox;

    private Map<String, TextField> nutrientAmountFields =
            new HashMap<>();

    public SupplementRegisterPage(
            DashboardController controller,
            Runnable onSaved
    ) {
        this.controller = controller;
        this.onSaved = onSaved;
    }

    public VBox create() {
        VBox root = new VBox(22);
        root.setPadding(new Insets(28));

        Label title = new Label("영양제 등록");
        title.setStyle(
                "-fx-font-size: 26px;"
                        + "-fx-font-weight: bold;"
                        + "-fx-text-fill: #222222;"
        );

        Label subtitle =
                new Label("영양제 정보와 포함된 성분 함량을 입력하세요.");

        subtitle.setStyle(
                "-fx-font-size: 13px;"
                        + "-fx-text-fill: #777777;"
        );

        VBox formCard = createFormCard();
        VBox registeredSection = createRegisteredSection();

        root.getChildren().addAll(
                title,
                subtitle,
                formCard,
                registeredSection
        );

        return root;
    }

    private VBox createFormCard() {
        VBox card = new VBox(18);
        card.setPadding(new Insets(24));

        card.setStyle(
                "-fx-background-color: white;"
                        + "-fx-background-radius: 18;"
                        + "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.07), 12, 0, 0, 3);"
        );

        nameField = createTextField("예: 비타민D 영양제");
        pillsPerTimeField = createTextField("예: 1");
        totalPillsField = createTextField("예: 60");

        GridPane basicGrid = new GridPane();
        basicGrid.setHgap(18);
        basicGrid.setVgap(14);

        basicGrid.add(createLabel("영양제 이름"), 0, 0);
        basicGrid.add(nameField, 1, 0);

        basicGrid.add(createLabel("1회 복용 알 수"), 0, 1);
        basicGrid.add(pillsPerTimeField, 1, 1);

        basicGrid.add(createLabel("총 수량"), 0, 2);
        basicGrid.add(totalPillsField, 1, 2);

        basicGrid.add(createLabel("복용 시간"), 0, 3);
        basicGrid.add(createIntakeTimeBox(), 1, 3);

        Label nutrientTitle = new Label("포함 성분 선택");
        nutrientTitle.setStyle(
                "-fx-font-size: 18px;"
                        + "-fx-font-weight: bold;"
                        + "-fx-text-fill: #222222;"
        );

        nutrientSearchField = new TextField();
        nutrientSearchField.setPromptText("성분명 검색 예: 비타민D");
        nutrientSearchField.setPrefWidth(260);

        nutrientInputBox = new VBox(10);

        refreshNutrientRows("");

        nutrientSearchField.textProperty().addListener(
                (obs, oldValue, newValue) -> refreshNutrientRows(newValue)
        );

        Button saveButton = new Button("영양제 저장");
        saveButton.setPrefWidth(160);
        saveButton.setPrefHeight(42);

        saveButton.setStyle(
                "-fx-background-color: #7C3AED;"
                        + "-fx-background-radius: 12;"
                        + "-fx-text-fill: white;"
                        + "-fx-font-size: 14px;"
                        + "-fx-font-weight: bold;"
        );

        saveButton.setOnAction(event -> saveSupplement());

        card.getChildren().addAll(
                basicGrid,
                nutrientTitle,
                nutrientSearchField,
                nutrientInputBox,
                saveButton
        );

        return card;
    }

    private VBox createIntakeTimeBox() {
        VBox box = new VBox(8);

        intakeTimeCheckBoxes.clear();

        for (IntakeTime time : IntakeTime.values()) {
            CheckBox checkBox = new CheckBox(time.getDisplayName());
            intakeTimeCheckBoxes.put(time, checkBox);
            box.getChildren().add(checkBox);
        }

        return box;
    }

    private List<IntakeTime> getSelectedIntakeTimes() {
        List<IntakeTime> selectedTimes = new ArrayList<>();

        for (IntakeTime time : intakeTimeCheckBoxes.keySet()) {
            CheckBox checkBox = intakeTimeCheckBoxes.get(time);

            if (checkBox.isSelected()) {
                selectedTimes.add(time);
            }
        }

        return selectedTimes;
    }

    private void refreshNutrientRows(String keyword) {
        if (nutrientInputBox == null) {
            return;
        }

        nutrientInputBox.getChildren().clear();

        String search = keyword == null
                ? ""
                : keyword.trim().toLowerCase();

        for (String nutrientName : controller.getAvailableNutrientNames()) {
            if (!search.isEmpty()
                    && !nutrientName.toLowerCase().contains(search)) {
                continue;
            }

            nutrientInputBox.getChildren().add(
                    createNutrientRow(nutrientName)
            );
        }

        if (nutrientInputBox.getChildren().isEmpty()) {
            Label empty = new Label("검색된 성분이 없습니다.");
            empty.setStyle(
                    "-fx-font-size: 13px;"
                            + "-fx-text-fill: #777777;"
            );

            nutrientInputBox.getChildren().add(empty);
        }
    }

    private HBox createNutrientRow(String nutrientName) {
        HBox row = new HBox(12);
        row.setAlignment(Pos.CENTER_LEFT);
        row.setPadding(new Insets(10));

        row.setStyle(
                "-fx-background-color: #F9FAFB;"
                        + "-fx-background-radius: 12;"
        );

        CheckBox checkBox = new CheckBox(nutrientName);
        checkBox.setPrefWidth(180);

        TextField amountField =
                nutrientAmountFields.getOrDefault(
                        nutrientName,
                        new TextField()
                );

        amountField.setPromptText("함량 입력");
        amountField.setPrefWidth(120);

        boolean hasText =
                amountField.getText() != null
                        && !amountField.getText().trim().isEmpty();

        checkBox.setSelected(hasText);
        amountField.setDisable(!hasText);

        Label unitLabel =
                new Label(
                        controller.getUnitOfNutrient(nutrientName)
                );

        unitLabel.setStyle(
                "-fx-font-size: 13px;"
                        + "-fx-text-fill: #666666;"
        );

        checkBox.selectedProperty().addListener(
                (obs, oldValue, newValue) -> {
                    amountField.setDisable(!newValue);

                    if (!newValue) {
                        amountField.clear();
                    }
                }
        );

        nutrientAmountFields.put(nutrientName, amountField);

        row.getChildren().addAll(
                checkBox,
                amountField,
                unitLabel
        );

        return row;
    }

    private VBox createRegisteredSection() {
        VBox section = new VBox(14);

        Label title = new Label("등록된 영양제");
        title.setStyle(
                "-fx-font-size: 22px;"
                        + "-fx-font-weight: bold;"
                        + "-fx-text-fill: #222222;"
        );

        registeredListBox = new VBox(12);

        refreshRegisteredList();

        section.getChildren().addAll(
                title,
                registeredListBox
        );

        return section;
    }

    private void refreshRegisteredList() {
        if (registeredListBox == null) {
            return;
        }

        registeredListBox.getChildren().clear();

        for (Supplement supplement : controller.getSupplements()) {
            RegisteredSupplementCard card =
                    new RegisteredSupplementCard(
                            supplement,

                            () -> {
                                Alert confirm =
                                        new Alert(Alert.AlertType.CONFIRMATION);

                                confirm.setTitle("삭제 확인");
                                confirm.setHeaderText(null);
                                confirm.setContentText(
                                        supplement.getName()
                                                + "을(를) 삭제할까요?"
                                );

                                confirm.showAndWait().ifPresent(response -> {
                                    if (response == ButtonType.OK) {
                                        boolean removed =
                                                controller.deleteSupplement(
                                                        supplement.getName()
                                                );

                                        if (removed) {
                                            showAlert(
                                                    "삭제 완료",
                                                    supplement.getName()
                                                            + " 삭제되었습니다."
                                            );

                                            refreshRegisteredList();

                                            if (onSaved != null) {
                                                onSaved.run();
                                            }
                                        }
                                    }
                                });
                            },

                            () -> {
                                SupplementEditDialog dialog =
                                        new SupplementEditDialog(supplement);

                                SupplementEditDialog.EditResult result =
                                        dialog.showDialog();

                                if (result != null) {
                                    try {
                                        controller.updateSupplementInfo(
                                                supplement.getName(),
                                                result.getTotalPills(),
                                                result.getRemainingPills(),
                                                result.getIntakeTimes()
                                        );

                                        showAlert(
                                                "수정 완료",
                                                "영양제 정보가 수정되었습니다."
                                        );

                                        refreshRegisteredList();

                                        if (onSaved != null) {
                                            onSaved.run();
                                        }

                                    } catch (Exception e) {
                                        showAlert(
                                                "입력 오류",
                                                e.getMessage()
                                        );
                                    }
                                }
                            }
                    );

            registeredListBox.getChildren().add(
                    card.create()
            );
        }
    }

    private void saveSupplement() {
        try {
            SupplementCreateRequest request =
                    new SupplementCreateRequest(
                            nameField.getText(),
                            Integer.parseInt(
                                    pillsPerTimeField.getText().trim()
                            ),
                            Integer.parseInt(
                                    totalPillsField.getText().trim()
                            ),
                            getSelectedIntakeTimes()
                    );

            for (String nutrientName : nutrientAmountFields.keySet()) {
                TextField field =
                        nutrientAmountFields.get(nutrientName);

                if (!field.isDisabled()
                        && !field.getText().trim().isEmpty()) {

                    request.addNutrientInput(
                            new NutrientInput(
                                    nutrientName,
                                    Double.parseDouble(
                                            field.getText().trim()
                                    )
                            )
                    );
                }
            }

            controller.createSupplement(request);

            showAlert(
                    "저장 완료",
                    "영양제가 등록되었습니다."
            );

            clearForm();
            refreshRegisteredList();

            if (onSaved != null) {
                onSaved.run();
            }

        } catch (Exception e) {
            showAlert(
                    "입력 오류",
                    e.getMessage()
            );
        }
    }

    private void clearForm() {
        nameField.clear();
        pillsPerTimeField.clear();
        totalPillsField.clear();
        nutrientSearchField.clear();

        for (CheckBox checkBox : intakeTimeCheckBoxes.values()) {
            checkBox.setSelected(false);
        }

        for (TextField field : nutrientAmountFields.values()) {
            field.clear();
            field.setDisable(true);
        }

        refreshNutrientRows("");
    }

    private Label createLabel(String text) {
        Label label = new Label(text);

        label.setStyle(
                "-fx-font-size: 14px;"
                        + "-fx-font-weight: bold;"
                        + "-fx-text-fill: #333333;"
        );

        return label;
    }

    private TextField createTextField(String prompt) {
        TextField field = new TextField();
        field.setPromptText(prompt);
        field.setPrefWidth(220);

        return field;
    }

    private void showAlert(String title, String message) {
        Alert alert =
                new Alert(Alert.AlertType.INFORMATION);

        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}