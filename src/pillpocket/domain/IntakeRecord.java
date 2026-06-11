package pillpocket.domain;

import pillpocket.exception.InvalidInputException;

import java.time.LocalDate;

public class IntakeRecord {

    private Supplement supplement;
    private LocalDate intakeDate;
    private IntakeTime intakeTime;
    private int takenPills;

    public IntakeRecord(
            Supplement supplement,
            LocalDate intakeDate,
            IntakeTime intakeTime,
            int takenPills
    ) {
        if (supplement == null) {
            throw new InvalidInputException("복용 영양제 정보가 없습니다.");
        }

        if (intakeDate == null) {
            throw new InvalidInputException("복용 날짜 정보가 없습니다.");
        }

        if (intakeTime == null) {
            throw new InvalidInputException("복용 시간 정보가 없습니다.");
        }

        if (takenPills <= 0) {
            throw new InvalidInputException("복용 알 수는 1 이상이어야 합니다.");
        }

        this.supplement = supplement;
        this.intakeDate = intakeDate;
        this.intakeTime = intakeTime;
        this.takenPills = takenPills;
    }

    public Supplement getSupplement() {
        return supplement;
    }

    public LocalDate getIntakeDate() {
        return intakeDate;
    }

    public IntakeTime getIntakeTime() {
        return intakeTime;
    }

    public int getTakenPills() {
        return takenPills;
    }
}