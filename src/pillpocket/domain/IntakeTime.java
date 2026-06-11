package pillpocket.domain;

public enum IntakeTime {

    MORNING("아침"),
    LUNCH("점심"),
    DINNER("저녁"),
    BEFORE_SLEEP("취침 전");

    private final String displayName;

    IntakeTime(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public static IntakeTime fromText(String text) {

        String value = text.trim();

        for (IntakeTime time : IntakeTime.values()) {

            if (time.name().equals(value)) {
                return time;
            }

            if (time.getDisplayName().equals(value)) {
                return time;
            }
        }

        throw new IllegalArgumentException(
                "복용 시간 변환 오류: " + text
        );
    }

    @Override
    public String toString() {
        return displayName;
    }
}