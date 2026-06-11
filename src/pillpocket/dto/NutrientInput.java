package pillpocket.dto;

import pillpocket.util.InputValidator;

public class NutrientInput {

    private String nutrientName;
    private double amount;

    public NutrientInput(
            String nutrientName,
            double amount
    ) {
        InputValidator.validateText(
                nutrientName,
                "성분명"
        );

        InputValidator.validatePositiveDouble(
                amount,
                "성분 함량"
        );

        this.nutrientName =
                nutrientName.trim();

        this.amount = amount;
    }

    public String getNutrientName() {
        return nutrientName;
    }

    public double getAmount() {
        return amount;
    }
}