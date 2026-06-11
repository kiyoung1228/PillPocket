package pillpocket.domain;

public enum AgeGroup {
    AGE_15_18("15-18"),
    AGE_19_29("19-29"),
    AGE_30_49("30-49"),
    AGE_50_64("50-64"),
    AGE_65_74("65-74"),
    AGE_75_PLUS("75 이상");

    private final String displayName;

    AgeGroup(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }

    public static AgeGroup fromAge(int age) {
        if (age <= 18) {
            return AGE_15_18;
        } else if (age <= 29) {
            return AGE_19_29;
        } else if (age <= 49) {
            return AGE_30_49;
        } else if (age <= 64) {
            return AGE_50_64;
        } else if (age <= 74) {
            return AGE_65_74;
        } else {
            return AGE_75_PLUS;
        }
    }
}