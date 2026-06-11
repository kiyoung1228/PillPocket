package pillpocket.ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import pillpocket.controller.DashboardController;
import pillpocket.domain.Gender;
import pillpocket.domain.UserProfile;

public class UserProfilePage {

    private DashboardController controller;
    private Runnable onSaved;

    public UserProfilePage(
            DashboardController controller,
            Runnable onSaved
    ) {
        this.controller = controller;
        this.onSaved = onSaved;
    }

    public VBox create() {

        VBox root = new VBox(22);
        root.setPadding(new Insets(28));

        Label title = new Label("사용자 정보");
        title.setStyle(
                "-fx-font-size: 26px;"
                        + "-fx-font-weight: bold;"
                        + "-fx-text-fill: #222222;"
        );

        Label subtitle = new Label("성별과 나이에 따라 영양소 권장량 기준이 달라집니다.");
        subtitle.setStyle(
                "-fx-font-size: 13px;"
                        + "-fx-text-fill: #777777;"
        );

        VBox card = createProfileCard();

        root.getChildren().addAll(
                title,
                subtitle,
                card
        );

        return root;
    }

    private VBox createProfileCard() {

        UserProfile user = controller.getUser();

        VBox card = new VBox(20);
        card.setPadding(new Insets(24));

        card.setStyle(
                "-fx-background-color: white;"
                        + "-fx-background-radius: 18;"
                        + "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.07), 12, 0, 0, 3);"
        );

        Label genderTitle = createTitleLabel("성별");

        ToggleGroup genderGroup = new ToggleGroup();

        RadioButton maleButton = new RadioButton("남자");
        RadioButton femaleButton = new RadioButton("여자");

        maleButton.setToggleGroup(genderGroup);
        femaleButton.setToggleGroup(genderGroup);

        if (user.getGender() == Gender.MALE) {
            maleButton.setSelected(true);
        } else {
            femaleButton.setSelected(true);
        }

        HBox genderBox = new HBox(16);
        genderBox.getChildren().addAll(
                maleButton,
                femaleButton
        );

        Label ageTitle = createTitleLabel("나이");

        Spinner<Integer> ageSpinner =
                new Spinner<>(15, 100, user.getAge());

        ageSpinner.setEditable(false);
        ageSpinner.setPrefWidth(140);

        Label resultLabel = new Label(
                "현재 기준: "
                        + user.getGender().getDisplayName()
                        + " / "
                        + user.getAge()
                        + "세 / "
                        + user.getAgeGroup().getDisplayName()
        );

        resultLabel.setStyle(
                "-fx-font-size: 13px;"
                        + "-fx-text-fill: #666666;"
        );

        Button saveButton = new Button("저장");
        saveButton.setPrefWidth(120);
        saveButton.setPrefHeight(40);

        saveButton.setStyle(
                "-fx-background-color: #7C3AED;"
                        + "-fx-background-radius: 12;"
                        + "-fx-text-fill: white;"
                        + "-fx-font-size: 14px;"
                        + "-fx-font-weight: bold;"
        );

        saveButton.setOnAction(event -> {

            Gender gender;

            if (maleButton.isSelected()) {
                gender = Gender.MALE;
            } else {
                gender = Gender.FEMALE;
            }

            int age = ageSpinner.getValue();

            controller.updateUserProfile(gender, age);

            UserProfile updated = controller.getUser();

            resultLabel.setText(
                    "현재 기준: "
                            + updated.getGender().getDisplayName()
                            + " / "
                            + updated.getAge()
                            + "세 / "
                            + updated.getAgeGroup().getDisplayName()
            );

            showAlert(
                    "저장 완료",
                    "사용자 정보가 변경되었습니다."
            );

            if (onSaved != null) {
                onSaved.run();
            }
        });

        HBox buttonBox = new HBox(saveButton);
        buttonBox.setAlignment(Pos.CENTER_LEFT);

        card.getChildren().addAll(
                genderTitle,
                genderBox,
                ageTitle,
                ageSpinner,
                resultLabel,
                buttonBox
        );

        return card;
    }

    private Label createTitleLabel(String text) {

        Label label = new Label(text);
        label.setStyle(
                "-fx-font-size: 16px;"
                        + "-fx-font-weight: bold;"
                        + "-fx-text-fill: #222222;"
        );

        return label;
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