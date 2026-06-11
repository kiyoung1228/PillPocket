package pillpocket.component;

import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class SideMenu {

    public Button dashboardButton;
    public Button profileButton;
    public Button analysisButton;
    public Button registerButton;
    public Button scheduleButton;
    public Button stockButton;

    public VBox create() {

        VBox menu = new VBox(14);
        menu.setPadding(new Insets(24));
        menu.setPrefWidth(210);

        menu.setStyle(
                "-fx-background-color: #FFFFFF;"
                        + "-fx-border-color: #E5E7EB;"
                        + "-fx-border-width: 0 1 0 0;"
        );

        Label title = new Label("PillPocket");
        title.setStyle(
                "-fx-font-size: 24px;"
                        + "-fx-font-weight: bold;"
                        + "-fx-text-fill: #7C3AED;"
        );

        dashboardButton = createButton("대시보드");
        profileButton = createButton("사용자 정보");
        analysisButton = createButton("성분 분석");
        registerButton = createButton("영양제 등록");
        scheduleButton = createButton("복용 체크");
        stockButton = createButton("재고 관리");

        menu.getChildren().addAll(
                title,
                dashboardButton,
                profileButton,
                analysisButton,
                registerButton,
                scheduleButton,
                stockButton
        );

        return menu;
    }

    private Button createButton(String text) {
        Button button = new Button(text);

        button.setPrefWidth(160);
        button.setPrefHeight(42);

        button.setStyle(
                "-fx-background-color: #F3F4F6;"
                        + "-fx-background-radius: 12;"
                        + "-fx-text-fill: #333333;"
                        + "-fx-font-size: 14px;"
                        + "-fx-font-weight: bold;"
        );

        return button;
    }
}