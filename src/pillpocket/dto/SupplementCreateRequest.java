package pillpocket.dto;

import pillpocket.domain.IntakeTime;
import pillpocket.exception.InvalidInputException;
import pillpocket.util.InputValidator;

import java.util.ArrayList;
import java.util.List;

public class SupplementCreateRequest {

    private String name;
    private int pillsPerTime;
    private int totalPills;
    private List<IntakeTime> intakeTimes;
    private List<NutrientInput> nutrientInputs = new ArrayList<>();

    public SupplementCreateRequest(
            String name,
            int pillsPerTime,
            int totalPills,
            List<IntakeTime> intakeTimes
    ) {
        InputValidator.validateText(name, "영양제 이름");
        InputValidator.validatePositiveInt(pillsPerTime, "1회 복용 알 수");
        InputValidator.validatePositiveInt(totalPills, "총 수량");

        if (intakeTimes == null || intakeTimes.isEmpty()) {
            throw new InvalidInputException("복용 시간은 최소 1개 이상 선택해야 합니다.");
        }

        this.name = name.trim();
        this.pillsPerTime = pillsPerTime;
        this.totalPills = totalPills;
        this.intakeTimes = new ArrayList<>(intakeTimes);
    }

    public void addNutrientInput(NutrientInput nutrientInput) {
        if (nutrientInput == null) {
            throw new InvalidInputException("성분 입력 정보가 없습니다.");
        }

        nutrientInputs.add(nutrientInput);
    }

    public String getName() {
        return name;
    }

    public int getPillsPerTime() {
        return pillsPerTime;
    }

    public int getTotalPills() {
        return totalPills;
    }

    public List<IntakeTime> getIntakeTimes() {
        return intakeTimes;
    }

    public int getTimesPerDay() {
        return intakeTimes.size();
    }

    public List<NutrientInput> getNutrientInputs() {
        return nutrientInputs;
    }
}