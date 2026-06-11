package pillpocket.domain;

public class AnalysisResult {

    private String nutrientName;
    private double totalAmount;
    private double recommendedAmount;
    private double upperLimit;
    private String unit;
    private String status;

    private double recommendedRate;
    private double upperRate;
    private double progressRate;

    public AnalysisResult(
            String nutrientName,
            double totalAmount,
            double recommendedAmount,
            double upperLimit,
            String unit,
            String status,
            double recommendedRate,
            double upperRate,
            double progressRate
    ) {
        this.nutrientName = nutrientName;
        this.totalAmount = totalAmount;
        this.recommendedAmount = recommendedAmount;
        this.upperLimit = upperLimit;
        this.unit = unit;
        this.status = status;
        this.recommendedRate = recommendedRate;
        this.upperRate = upperRate;
        this.progressRate = progressRate;
    }

    public String getNutrientName() {
        return nutrientName;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public double getRecommendedAmount() {
        return recommendedAmount;
    }

    public double getUpperLimit() {
        return upperLimit;
    }

    public String getUnit() {
        return unit;
    }

    public String getStatus() {
        return status;
    }

    public double getRecommendedRate() {
        return recommendedRate;
    }

    public double getUpperRate() {
        return upperRate;
    }

    public double getProgressRate() {
        return progressRate;
    }
}