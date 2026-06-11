package pillpocket.domain;

public class AnalysisSummary {

    private int totalCount;
    private int lackCount;
    private int normalCount;
    private int overdoseCount;

    public AnalysisSummary(
            int totalCount,
            int lackCount,
            int normalCount,
            int overdoseCount
    ) {
        this.totalCount = totalCount;
        this.lackCount = lackCount;
        this.normalCount = normalCount;
        this.overdoseCount = overdoseCount;
    }

    public int getTotalCount() {
        return totalCount;
    }

    public int getLackCount() {
        return lackCount;
    }

    public int getNormalCount() {
        return normalCount;
    }

    public int getOverdoseCount() {
        return overdoseCount;
    }
}