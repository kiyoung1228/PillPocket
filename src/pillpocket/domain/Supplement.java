package pillpocket.domain;

import pillpocket.exception.DuplicateNutrientException;
import pillpocket.exception.InvalidInputException;
import pillpocket.util.InputValidator;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Supplement {

    private String name;
    private int pillsPerTime;
    private int totalPills;
    private int remainingPills;

    private List<IntakeTime> intakeTimes = new ArrayList<>();
    private List<Nutrient> nutrients = new ArrayList<>();
    private List<IntakeRecord> intakeRecords = new ArrayList<>();

    public Supplement(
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
        this.remainingPills = totalPills;
        this.intakeTimes = new ArrayList<>(intakeTimes);
    }

    public void addNutrient(Nutrient nutrient) {
        if (nutrient == null) {
            throw new InvalidInputException("성분 정보가 없습니다.");
        }

        for (int i = 0; i < nutrients.size(); i++) {
            Nutrient existing = nutrients.get(i);

            if (existing.getName().equals(nutrient.getName())) {
                throw new DuplicateNutrientException(
                        "이미 등록된 성분입니다: " + nutrient.getName()
                );
            }
        }

        nutrients.add(nutrient);
    }

    public void removeNutrient(String nutrientName) {
        InputValidator.validateText(nutrientName, "성분명");

        for (int i = 0; i < nutrients.size(); i++) {
            Nutrient nutrient = nutrients.get(i);

            if (nutrient.getName().equals(nutrientName)) {
                nutrients.remove(i);
                break;
            }
        }
    }

    public void updateIntakeInfo(
            int pillsPerTime,
            List<IntakeTime> intakeTimes
    ) {
        InputValidator.validatePositiveInt(pillsPerTime, "1회 복용 알 수");

        if (intakeTimes == null || intakeTimes.isEmpty()) {
            throw new InvalidInputException("복용 시간은 최소 1개 이상 선택해야 합니다.");
        }

        this.pillsPerTime = pillsPerTime;
        this.intakeTimes = new ArrayList<>(intakeTimes);
    }

    public void updateTotalPills(int totalPills) {
        InputValidator.validatePositiveInt(totalPills, "총 수량");

        this.totalPills = totalPills;

        if (remainingPills > totalPills) {
            remainingPills = totalPills;
        }
    }

    public void updateRemainingPills(int remainingPills) {
        InputValidator.validateNonNegativeInt(remainingPills, "남은 수량");

        if (remainingPills > totalPills) {
            throw new InvalidInputException("남은 수량은 총 수량보다 클 수 없습니다.");
        }

        this.remainingPills = remainingPills;
    }

    public boolean hasTakenToday() {
        for (int i = 0; i < intakeTimes.size(); i++) {
            IntakeTime time = intakeTimes.get(i);

            if (!hasTakenToday(time)) {
                return false;
            }
        }

        return true;
    }

    public boolean hasTakenToday(IntakeTime intakeTime) {
        return hasTakenOn(LocalDate.now(), intakeTime);
    }

    public boolean hasTakenOn(
            LocalDate date,
            IntakeTime intakeTime
    ) {
        if (date == null) {
            throw new InvalidInputException("날짜 정보가 없습니다.");
        }

        if (intakeTime == null) {
            throw new InvalidInputException("복용 시간 정보가 없습니다.");
        }

        for (int i = 0; i < intakeRecords.size(); i++) {
            IntakeRecord record = intakeRecords.get(i);

            if (record.getIntakeDate().equals(date)
                    && record.getIntakeTime() == intakeTime) {
                return true;
            }
        }

        return false;
    }

    public boolean takeToday() {
        boolean changed = false;

        for (int i = 0; i < intakeTimes.size(); i++) {
            IntakeTime time = intakeTimes.get(i);

            if (!hasTakenToday(time)) {
                takeToday(time);
                changed = true;
            }
        }

        return changed;
    }

    public boolean takeToday(IntakeTime intakeTime) {
        if (hasTakenToday(intakeTime)) {
            return false;
        }

        IntakeRecord record =
                new IntakeRecord(
                        this,
                        LocalDate.now(),
                        intakeTime,
                        pillsPerTime
                );

        intakeRecords.add(record);

        remainingPills = remainingPills - pillsPerTime;

        if (remainingPills < 0) {
            remainingPills = 0;
        }

        return true;
    }

    public boolean cancelToday() {
        boolean changed = false;

        for (int i = 0; i < intakeTimes.size(); i++) {
            IntakeTime time = intakeTimes.get(i);

            if (hasTakenToday(time)) {
                cancelToday(time);
                changed = true;
            }
        }

        return changed;
    }

    public boolean cancelToday(IntakeTime intakeTime) {
        IntakeRecord todayRecord = null;

        for (int i = 0; i < intakeRecords.size(); i++) {
            IntakeRecord record = intakeRecords.get(i);

            if (record.getIntakeDate().equals(LocalDate.now())
                    && record.getIntakeTime() == intakeTime) {
                todayRecord = record;
                break;
            }
        }

        if (todayRecord == null) {
            return false;
        }

        intakeRecords.remove(todayRecord);

        remainingPills = remainingPills + todayRecord.getTakenPills();

        if (remainingPills > totalPills) {
            remainingPills = totalPills;
        }

        return true;
    }

    public int getDailyPills() {
        return pillsPerTime * getTimesPerDay();
    }

    public String getIntakeTimeDisplayText() {
        String result = "";

        for (int i = 0; i < intakeTimes.size(); i++) {
            IntakeTime time = intakeTimes.get(i);

            result = result + time.getDisplayName();

            if (i != intakeTimes.size() - 1) {
                result = result + ", ";
            }
        }

        return result;
    }

    public String getName() {
        return name;
    }

    public int getPillsPerTime() {
        return pillsPerTime;
    }

    public int getTimesPerDay() {
        return intakeTimes.size();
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

    public IntakeTime getIntakeTime() {
        return intakeTimes.get(0);
    }

    public List<Nutrient> getNutrients() {
        return nutrients;
    }

    public List<IntakeRecord> getIntakeRecords() {
        return intakeRecords;
    }
}