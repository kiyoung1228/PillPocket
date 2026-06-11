package pillpocket.ui;

import javafx.geometry.Insets;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.*;
import pillpocket.component.*;
import pillpocket.controller.DashboardController;
import pillpocket.domain.*;

public class DashboardView {

    private DashboardController controller;
    private BorderPane root;
    private StackPane contentArea;

    public DashboardView(DashboardController controller) {
        this.controller = controller;
    }

    public Parent createView() {

        root = new BorderPane();
        root.setStyle("-fx-background-color: #F6F7FB;");

        SideMenu sideMenu = new SideMenu();
        VBox menu = sideMenu.create();

        contentArea = new StackPane();

        root.setLeft(menu);
        root.setCenter(contentArea);

        sideMenu.dashboardButton.setOnAction(event -> showDashboard());
        sideMenu.profileButton.setOnAction(event -> showProfile());
        sideMenu.analysisButton.setOnAction(event -> showAnalysis());
        sideMenu.registerButton.setOnAction(event -> showRegister());
        sideMenu.scheduleButton.setOnAction(event -> showSchedule());
        sideMenu.stockButton.setOnAction(event -> showStock());

        showDashboard();

        return root;
    }

    private void setPage(Parent page) {

        ScrollPane scrollPane = new ScrollPane(page);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background-color: transparent;");

        contentArea.getChildren().clear();
        contentArea.getChildren().add(scrollPane);
    }

    private void showDashboard() {

        VBox content = new VBox(24);
        content.setPadding(new Insets(28));

        HBox topSection = new HBox(18);
        VBox leftSection = new VBox(18);
        VBox rightSection = new VBox(18);

        leftSection.getChildren().addAll(
                createHeader(),
                createSummarySection(),
                createQuickActionSection(),
                createAnalysisPreview()
        );

        rightSection.getChildren().addAll(
                new TodayProgressCard(
                        controller.getTodayTakeRate()
                ).create(),
                createStockAlertSection()
        );

        HBox.setHgrow(leftSection, Priority.ALWAYS);

        topSection.getChildren().addAll(
                leftSection,
                rightSection
        );

        content.getChildren().add(topSection);
        content.getChildren().add(createBottomSection());

        setPage(content);
    }

    private void showProfile() {
        setPage(
                new UserProfilePage(
                        controller,
                        this::showDashboard
                ).create()
        );
    }

    private void showAnalysis() {
        setPage(
                new AnalysisPage(controller).create()
        );
    }

    private void showRegister() {
        setPage(
                new SupplementRegisterPage(
                        controller,
                        this::showDashboard
                ).create()
        );
    }

    private void showSchedule() {
        setPage(
                new SchedulePage(controller).create()
        );
    }

    private void showStock() {
        setPage(
                new StockPage(controller).create()
        );
    }

    private VBox createHeader() {

        UserProfile user = controller.getUser();

        Label title = new Label("대시보드");
        title.setStyle(
                "-fx-font-size: 30px;"
                        + "-fx-font-weight: bold;"
                        + "-fx-text-fill: #222222;"
        );

        Label subtitle = new Label(
                user.getGender().getDisplayName()
                        + " / "
                        + user.getAge()
                        + "세 / "
                        + user.getAgeGroup().getDisplayName()
                        + " 기준"
        );

        subtitle.setStyle(
                "-fx-font-size: 14px;"
                        + "-fx-text-fill: #666666;"
        );

        VBox box = new VBox(6);
        box.getChildren().addAll(title, subtitle);

        return box;
    }

    private HBox createSummarySection() {

        AnalysisSummary summary =
                controller.getAnalysisSummary();

        HBox box = new HBox(14);

        box.getChildren().addAll(
                new SummaryCard("전체", summary.getTotalCount(), "#7C3AED").create(),
                new SummaryCard("부족", summary.getLackCount(), "#3B82F6").create(),
                new SummaryCard("적정", summary.getNormalCount(), "#22C55E").create(),
                new SummaryCard("과다", summary.getOverdoseCount(), "#EF4444").create()
        );

        return box;
    }

    private HBox createQuickActionSection() {

        HBox box = new HBox(12);

        box.getChildren().addAll(
                new QuickActionCard(
                        "영양제 등록",
                        this::showRegister
                ).create(),

                new QuickActionCard(
                        "복용 체크",
                        this::showSchedule
                ).create(),

                new QuickActionCard(
                        "재고 관리",
                        this::showStock
                ).create()
        );

        return box;
    }

    private VBox createAnalysisPreview() {

        VBox section = new VBox(14);

        Label title = new Label("성분 분석 미리보기");
        title.setStyle(
                "-fx-font-size: 21px;"
                        + "-fx-font-weight: bold;"
                        + "-fx-text-fill: #222222;"
        );

        VBox list = new VBox(12);

        int count = 0;

        for (AnalysisResult result :
                controller.getSortedAnalysisResults()) {

            if (count >= 3) {
                break;
            }

            list.getChildren().add(
                    new NutrientCard(result).create()
            );

            count++;
        }

        section.getChildren().addAll(
                title,
                list
        );

        return section;
    }

    private VBox createStockAlertSection() {

        VBox section =
                createWhiteSection("재고 알림");

        boolean hasAlert = false;

        for (StockStatus status :
                controller.getStockStatuses()) {

            if (status.isNeedReorder()) {
                section.getChildren().add(
                        new StockAlertCard(status).create()
                );

                hasAlert = true;
            }
        }

        if (!hasAlert) {
            section.getChildren().add(
                    createEmptyLabel("재구매가 필요한 영양제가 없습니다.")
            );
        }

        return section;
    }

    private HBox createBottomSection() {

        HBox wrapper = new HBox(18);

        VBox warningSection =
                createWhiteSection("경고 분석");

        VBox duplicateSection =
                createWhiteSection("중복 성분 합산");

        if (controller.getWarnings().isEmpty()) {
            warningSection.getChildren().add(
                    createEmptyLabel("현재 경고가 없습니다.")
            );
        } else {
            for (WarningMessage warning :
                    controller.getWarnings()) {

                warningSection.getChildren().add(
                        new WarningCard(warning).create()
                );
            }
        }

        if (controller.getDuplicateResults().isEmpty()) {
            duplicateSection.getChildren().add(
                    createEmptyLabel("중복 합산된 성분이 없습니다.")
            );
        } else {
            for (DuplicateNutrientResult result :
                    controller.getDuplicateResults()) {

                Label label = new Label(
                        result.getNutrientName()
                                + " : "
                                + result.getDuplicateCount()
                                + "개 영양제에 포함됨 "
                                + result.getSupplementNames()
                );

                label.setStyle(
                        "-fx-font-size: 13px;"
                                + "-fx-text-fill: #444444;"
                );

                duplicateSection.getChildren().add(label);
            }
        }

        HBox.setHgrow(
                warningSection,
                Priority.ALWAYS
        );

        HBox.setHgrow(
                duplicateSection,
                Priority.ALWAYS
        );

        wrapper.getChildren().addAll(
                warningSection,
                duplicateSection
        );

        return wrapper;
    }

    private VBox createWhiteSection(
            String titleText
    ) {

        VBox section = new VBox(12);
        section.setPadding(new Insets(18));

        section.setStyle(
                "-fx-background-color: white;"
                        + "-fx-background-radius: 18;"
                        + "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.07), 12, 0, 0, 3);"
        );

        section.setPrefWidth(300);

        Label title =
                new Label(titleText);

        title.setStyle(
                "-fx-font-size: 18px;"
                        + "-fx-font-weight: bold;"
                        + "-fx-text-fill: #222222;"
        );

        section.getChildren().add(title);

        return section;
    }

    private Label createEmptyLabel(
            String text
    ) {

        Label label = new Label(text);
        label.setWrapText(true);
        label.setStyle(
                "-fx-font-size: 13px;"
                        + "-fx-text-fill: #777777;"
        );

        return label;
    }
}