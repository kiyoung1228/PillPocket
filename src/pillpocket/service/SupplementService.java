package pillpocket.service;

import pillpocket.domain.*;
import pillpocket.dto.NutrientInput;
import pillpocket.dto.SupplementCreateRequest;
import pillpocket.exception.InvalidInputException;
import pillpocket.exception.NotFoundException;
import pillpocket.repository.NutrientStandardRepository;
import pillpocket.repository.SupplementRepository;

import java.util.List;
import java.util.Optional;

public class SupplementService {

    private SupplementRepository supplementRepository;
    private NutrientStandardRepository standardRepository;
    private AppDataManager appDataManager;

    public SupplementService(
            SupplementRepository supplementRepository,
            NutrientStandardRepository standardRepository,
            AppDataManager appDataManager
    ) {
        this.supplementRepository = supplementRepository;
        this.standardRepository = standardRepository;
        this.appDataManager = appDataManager;
    }

    public void createSupplement(SupplementCreateRequest request) {

        if (request == null) {
            throw new InvalidInputException("영양제 등록 정보가 없습니다.");
        }

        if (request.getNutrientInputs().isEmpty()) {
            throw new InvalidInputException("영양성분은 최소 1개 이상 선택해야 합니다.");
        }

        Supplement supplement = new Supplement(
                request.getName(),
                request.getPillsPerTime(),
                request.getTotalPills(),
                request.getIntakeTimes()
        );

        supplementRepository.save(supplement);

        List<NutrientInput> nutrientInputs =
                request.getNutrientInputs();

        for (int i = 0; i < nutrientInputs.size(); i++) {

            NutrientInput input =
                    nutrientInputs.get(i);

            addNutrientToSupplement(
                    request.getName(),
                    input.getNutrientName(),
                    input.getAmount()
            );
        }

        autoSave();
    }

    public void addSupplement(Supplement supplement) {
        supplementRepository.save(supplement);
        autoSave();
    }

    public void addNutrientToSupplement(
            String supplementName,
            String nutrientName,
            double amount
    ) {
        Supplement supplement =
                getSupplementOrThrow(supplementName);

        Optional<NutrientStandard> standardOptional =
                standardRepository.findByNutrientName(nutrientName);

        if (standardOptional.isEmpty()) {
            throw new NotFoundException(
                    "기준표에 없는 성분입니다: " + nutrientName
            );
        }

        NutrientStandard standard =
                standardOptional.get();

        Nutrient nutrient = new Nutrient(
                nutrientName,
                amount,
                standard.getUnit()
        );

        supplement.addNutrient(nutrient);

        autoSave();
    }

    public void removeNutrientFromSupplement(
            String supplementName,
            String nutrientName
    ) {
        Supplement supplement =
                getSupplementOrThrow(supplementName);

        supplement.removeNutrient(nutrientName);

        autoSave();
    }

    public void updateSupplementIntakeInfo(
            String supplementName,
            int pillsPerTime,
            List<IntakeTime> intakeTimes
    ) {
        Supplement supplement =
                getSupplementOrThrow(supplementName);

        supplement.updateIntakeInfo(
                pillsPerTime,
                intakeTimes
        );

        autoSave();
    }

    public void updateSupplementTotalPills(
            String supplementName,
            int totalPills
    ) {
        Supplement supplement =
                getSupplementOrThrow(supplementName);

        supplement.updateTotalPills(totalPills);

        autoSave();
    }

    public void updateSupplementRemainingPills(
            String supplementName,
            int remainingPills
    ) {
        Supplement supplement =
                getSupplementOrThrow(supplementName);

        supplement.updateRemainingPills(remainingPills);

        autoSave();
    }

    public List<String> getAvailableNutrientNames() {
        return standardRepository.findAllNutrientNames();
    }

    public String getUnitOfNutrient(String nutrientName) {
        return standardRepository.findUnitByNutrientName(nutrientName);
    }

    public List<Supplement> getAllSupplements() {
        return supplementRepository.findAll();
    }

    public boolean takeSupplementToday(String supplementName) {

        Supplement supplement =
                getSupplementOrThrow(supplementName);

        boolean result =
                supplement.takeToday();

        autoSave();

        return result;
    }

    public boolean takeSupplementToday(
            String supplementName,
            IntakeTime intakeTime
    ) {
        Supplement supplement =
                getSupplementOrThrow(supplementName);

        boolean result =
                supplement.takeToday(intakeTime);

        autoSave();

        return result;
    }

    public boolean cancelSupplementToday(String supplementName) {

        Supplement supplement =
                getSupplementOrThrow(supplementName);

        boolean result =
                supplement.cancelToday();

        autoSave();

        return result;
    }

    public boolean cancelSupplementToday(
            String supplementName,
            IntakeTime intakeTime
    ) {
        Supplement supplement =
                getSupplementOrThrow(supplementName);

        boolean result =
                supplement.cancelToday(intakeTime);

        autoSave();

        return result;
    }

    public boolean deleteSupplement(String supplementName) {

        boolean removed =
                supplementRepository.deleteByName(supplementName);

        if (removed) {
            autoSave();
        }

        return removed;
    }

    public Supplement getSupplementByName(String supplementName) {
        return getSupplementOrThrow(supplementName);
    }

    private Supplement getSupplementOrThrow(String supplementName) {

        Optional<Supplement> optional =
                supplementRepository.findByName(supplementName);

        if (optional.isEmpty()) {
            throw new NotFoundException(
                    "영양제를 찾을 수 없습니다: " + supplementName
            );
        }

        return optional.get();
    }

    private void autoSave() {

        if (appDataManager != null) {
            appDataManager.saveSupplements();
        }
    }
}