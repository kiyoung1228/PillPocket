package pillpocket.domain;

public class ScheduleStatus {

    private String supplementName;
    private IntakeTime intakeTime;
    private boolean takenToday;
    private String statusMessage;

    public ScheduleStatus(
            String supplementName,
            IntakeTime intakeTime,
            boolean takenToday,
            String statusMessage
    ) {
        this.supplementName = supplementName;
        this.intakeTime = intakeTime;
        this.takenToday = takenToday;
        this.statusMessage = statusMessage;
    }

    public String getSupplementName() {
        return supplementName;
    }

    public IntakeTime getIntakeTime() {
        return intakeTime;
    }

    public boolean isTakenToday() {
        return takenToday;
    }

    public String getStatusMessage() {
        return statusMessage;
    }
}