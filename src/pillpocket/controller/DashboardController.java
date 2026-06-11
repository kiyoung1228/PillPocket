package pillpocket.controller;

import pillpocket.domain.*;
import pillpocket.dto.SupplementCreateRequest;
import pillpocket.repository.NutrientStandardRepository;
import pillpocket.service.*;
import pillpocket.storage.UserProfileFileStorage;

import java.util.List;

public class DashboardController {

    private UserProfile user;
    private SupplementService supplementService;
    private NutritionAnalyzer nutritionAnalyzer;
    private AnalysisSummaryService summaryService;
    private AnalysisSortService sortService;
    private StockService stockService;
    private ScheduleService scheduleService;
    private WarningAnalyzer warningAnalyzer;
    private DuplicateNutrientAnalyzer duplicateAnalyzer;
    private UserProfileFileStorage userProfileStorage;

    public DashboardController(
            UserProfile user,
            SupplementService supplementService,
            NutrientStandardRepository standardRepository,
            UserProfileFileStorage userProfileStorage
    ) {
        this.user = user;
        this.supplementService = supplementService;
        this.userProfileStorage = userProfileStorage;

        this.nutritionAnalyzer =
                new NutritionAnalyzer(standardRepository);

        this.summaryService =
                new AnalysisSummaryService();

        this.sortService =
                new AnalysisSortService();

        this.stockService =
                new StockService();

        this.scheduleService =
                new ScheduleService();

        this.warningAnalyzer =
                new WarningAnalyzer();

        this.duplicateAnalyzer =
                new DuplicateNutrientAnalyzer();
    }

    public UserProfile getUser() {
        return user;
    }

    public void updateUserProfile(Gender gender, int age) {

        user =
                new UserProfile(
                        gender,
                        age
                );

        userProfileStorage.save(user);
    }

    public List<Supplement> getSupplements() {
        return supplementService.getAllSupplements();
    }

    public List<String> getAvailableNutrientNames() {
        return supplementService.getAvailableNutrientNames();
    }

    public String getUnitOfNutrient(String nutrientName) {
        return supplementService.getUnitOfNutrient(nutrientName);
    }

    public void createSupplement(SupplementCreateRequest request) {
        supplementService.createSupplement(request);
    }

    public boolean deleteSupplement(String supplementName) {
        return supplementService.deleteSupplement(supplementName);
    }

    public boolean takeSupplementToday(String supplementName) {
        return supplementService.takeSupplementToday(supplementName);
    }

    public boolean takeSupplementToday(
            String supplementName,
            IntakeTime intakeTime
    ) {
        return supplementService.takeSupplementToday(
                supplementName,
                intakeTime
        );
    }

    public boolean cancelSupplementToday(String supplementName) {
        return supplementService.cancelSupplementToday(supplementName);
    }

    public boolean cancelSupplementToday(
            String supplementName,
            IntakeTime intakeTime
    ) {
        return supplementService.cancelSupplementToday(
                supplementName,
                intakeTime
        );
    }

    public void updateRemainingPills(
            String supplementName,
            int remainingPills
    ) {
        supplementService.updateSupplementRemainingPills(
                supplementName,
                remainingPills
        );
    }

    public void updateSupplementInfo(
            String supplementName,
            int totalPills,
            int remainingPills,
            List<IntakeTime> intakeTimes
    ) {
        Supplement supplement =
                supplementService.getSupplementByName(supplementName);

        int pillsPerTime =
                supplement.getPillsPerTime();

        supplementService.updateSupplementTotalPills(
                supplementName,
                totalPills
        );

        supplementService.updateSupplementRemainingPills(
                supplementName,
                remainingPills
        );

        supplementService.updateSupplementIntakeInfo(
                supplementName,
                pillsPerTime,
                intakeTimes
        );
    }

    public double getTodayTakeRate() {

        List<ScheduleStatus> schedules =
                getSchedules();

        int totalCount =
                schedules.size();

        if (totalCount == 0) {
            return 0;
        }

        int takenCount =
                0;

        for (int i = 0; i < schedules.size(); i++) {

            ScheduleStatus schedule =
                    schedules.get(i);

            if (schedule.isTakenToday()) {
                takenCount++;
            }
        }

        return (double) takenCount / totalCount;
    }

    public List<AnalysisResult> getSortedAnalysisResults() {

        List<Supplement> supplements =
                getSupplements();

        List<AnalysisResult> results =
                nutritionAnalyzer.analyzePlannedIntake(
                        user,
                        supplements
                );

        return sortService.sortByStatusPriority(results);
    }

    public AnalysisSummary getAnalysisSummary() {
        return summaryService.summarize(
                getSortedAnalysisResults()
        );
    }

    public List<StockStatus> getStockStatuses() {
        return stockService.calculateAll(
                getSupplements()
        );
    }

    public List<ScheduleStatus> getSchedules() {
        return scheduleService.getTodaySchedule(
                getSupplements()
        );
    }

    public List<WarningMessage> getWarnings() {
        return warningAnalyzer.analyzeWarnings(
                getSortedAnalysisResults()
        );
    }

    public List<DuplicateNutrientResult> getDuplicateResults() {
        return duplicateAnalyzer.analyzeDuplicates(
                getSupplements()
        );
    }
}