package pillpocket.ui;

import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import pillpocket.component.FilterButton;
import pillpocket.component.NutrientCard;
import pillpocket.controller.DashboardController;
import pillpocket.domain.AnalysisResult;

import java.util.List;

public class AnalysisPage {

    private DashboardController controller;
    private VBox listBox;
    private HBox filterBox;

    private String selectedStatus = "전체";

    public AnalysisPage(DashboardController controller) {
        this.controller = controller;
    }

    public VBox create() {

        VBox root = new VBox(18);
        root.setPadding(new Insets(28));

        Label title = new Label("성분 분석 결과");
        title.setStyle(
                "-fx-font-size: 26px;"
                        + "-fx-font-weight: bold;"
                        + "-fx-text-fill: #222222;"
        );

        Label subtitle = new Label(
                "등록된 영양제를 모두 복용한다고 가정한 기준입니다."
        );
        subtitle.setStyle(
                "-fx-font-size: 13px;"
                        + "-fx-text-fill: #777777;"
        );

        filterBox = new HBox(10);
        refreshFilterButtons();

        listBox = new VBox(12);
        refreshList();

        root.getChildren().addAll(
                title,
                subtitle,
                filterBox,
                listBox
        );

        return root;
    }

    private void refreshFilterButtons() {

        filterBox.getChildren().clear();

        addFilterButton("전체");
        addFilterButton("부족");
        addFilterButton("적정");
        addFilterButton("과다");
    }

    private void addFilterButton(String status) {

        Button button =
                new FilterButton(
                        status,
                        selectedStatus.equals(status)
                ).create();

        button.setOnAction(event -> {
            selectedStatus = status;
            refreshFilterButtons();
            refreshList();
        });

        filterBox.getChildren().add(button);
    }

    private void refreshList() {

        if (listBox == null) {
            return;
        }

        listBox.getChildren().clear();

        List<AnalysisResult> results =
                controller.getSortedAnalysisResults();

        for (AnalysisResult result : results) {

            if (!selectedStatus.equals("전체")
                    && !result.getStatus().equals(selectedStatus)) {
                continue;
            }

            listBox.getChildren().add(
                    new NutrientCard(result).create()
            );
        }

        if (listBox.getChildren().isEmpty()) {
            Label empty = new Label(
                    selectedStatus + " 상태의 성분이 없습니다."
            );

            empty.setStyle(
                    "-fx-font-size: 14px;"
                            + "-fx-text-fill: #777777;"
            );

            listBox.getChildren().add(empty);
        }
    }
}