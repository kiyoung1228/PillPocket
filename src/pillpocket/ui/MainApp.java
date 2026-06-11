package pillpocket.ui;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import pillpocket.controller.DashboardController;
import pillpocket.domain.IntakeTime;
import pillpocket.domain.UserProfile;
import pillpocket.dto.NutrientInput;
import pillpocket.dto.SupplementCreateRequest;
import pillpocket.repository.NutrientStandardRepository;
import pillpocket.repository.SupplementRepository;
import pillpocket.service.AppDataManager;
import pillpocket.service.SupplementService;
import pillpocket.storage.SupplementFileStorage;
import pillpocket.storage.UserProfileFileStorage;

import java.util.List;

public class MainApp extends Application {

    @Override
    public void start(Stage stage) {

        NutrientStandardRepository standardRepository =
                new NutrientStandardRepository();

        SupplementRepository supplementRepository =
                new SupplementRepository();

        SupplementFileStorage storage =
                new SupplementFileStorage();

        AppDataManager appDataManager =
                new AppDataManager(
                        storage,
                        supplementRepository
                );

        appDataManager.loadSupplements();

        SupplementService supplementService =
                new SupplementService(
                        supplementRepository,
                        standardRepository,
                        appDataManager
                );

        UserProfileFileStorage userProfileStorage =
                new UserProfileFileStorage();

        UserProfile user =
                userProfileStorage.load();

        if (supplementService.getAllSupplements().isEmpty()) {
            createSampleData(supplementService);
        }

        DashboardController controller =
                new DashboardController(
                        user,
                        supplementService,
                        standardRepository,
                        userProfileStorage
                );

        DashboardView dashboardView =
                new DashboardView(controller);

        Scene scene =
                new Scene(
                        dashboardView.createView(),
                        1200,
                        800
                );

        stage.setTitle("PillPocket");
        stage.setScene(scene);
        stage.setResizable(true);
        stage.setMaximized(false);
        stage.setFullScreen(false);
        stage.centerOnScreen();
        stage.show();
    }

    private void createSampleData(
            SupplementService supplementService
    ) {
        SupplementCreateRequest vitaminD =
                new SupplementCreateRequest(
                        "비타민D 영양제",
                        1,
                        60,
                        List.of(IntakeTime.MORNING)
                );

        vitaminD.addNutrientInput(
                new NutrientInput("비타민D", 90)
        );

        vitaminD.addNutrientInput(
                new NutrientInput("아연", 30)
        );

        supplementService.createSupplement(vitaminD);

        SupplementCreateRequest multiVitamin =
                new SupplementCreateRequest(
                        "종합비타민",
                        1,
                        30,
                        List.of(IntakeTime.LUNCH)
                );

        multiVitamin.addNutrientInput(
                new NutrientInput("비타민D", 15)
        );

        multiVitamin.addNutrientInput(
                new NutrientInput("비타민C", 100)
        );

        multiVitamin.addNutrientInput(
                new NutrientInput("철", 12)
        );

        supplementService.createSupplement(multiVitamin);

        SupplementCreateRequest magnesium =
                new SupplementCreateRequest(
                        "마그네슘",
                        1,
                        5,
                        List.of(IntakeTime.MORNING, IntakeTime.DINNER)
                );

        magnesium.addNutrientInput(
                new NutrientInput("마그네슘", 150)
        );

        supplementService.createSupplement(magnesium);
    }

    public static void main(String[] args) {
        launch(args);
    }
}