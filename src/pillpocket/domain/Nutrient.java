package pillpocket.domain;

import pillpocket.util.InputValidator;

public class Nutrient {

    private String name;
    private double amount;
    private String unit;

    public Nutrient(
            String name,
            double amount,
            String unit
    ) {
        InputValidator.validateText(name, "성분명");
        InputValidator.validatePositiveDouble(amount, "성분 함량");
        InputValidator.validateText(unit, "단위");

        this.name = name.trim();
        this.amount = amount;
        this.unit = unit.trim();
    }

    public String getName() {
        return name;
    }

    public double getAmount() {
        return amount;
    }

    public String getUnit() {
        return unit;
    }
}