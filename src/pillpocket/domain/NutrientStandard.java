package pillpocket.domain;

public class NutrientStandard {
    private String nutrientName;
    private Gender gender;
    private AgeGroup ageGroup;
    private double recommendedAmount;
    private double upperLimit;
    private String unit;

    public NutrientStandard(String nutrientName, Gender gender, AgeGroup ageGroup,
                            double recommendedAmount, double upperLimit, String unit) {
        this.nutrientName = nutrientName;
        this.gender = gender;
        this.ageGroup = ageGroup;
        this.recommendedAmount = recommendedAmount;
        this.upperLimit = upperLimit;
        this.unit = unit;
    }

    public String getNutrientName() {
        return nutrientName;
    }

    public Gender getGender() {
        return gender;
    }

    public AgeGroup getAgeGroup() {
        return ageGroup;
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
}