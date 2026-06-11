package pillpocket.domain;

public class WarningMessage {

    private String nutrientName;
    private String message;
    private String level;

    public WarningMessage(
            String nutrientName,
            String message,
            String level
    ) {
        this.nutrientName = nutrientName;
        this.message = message;
        this.level = level;
    }

    public String getNutrientName() {
        return nutrientName;
    }

    public String getMessage() {
        return message;
    }

    public String getLevel() {
        return level;
    }
}