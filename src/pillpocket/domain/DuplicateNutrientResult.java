package pillpocket.domain;

import java.util.List;

public class DuplicateNutrientResult {

    private String nutrientName;
    private List<String> supplementNames;
    private int duplicateCount;

    public DuplicateNutrientResult(
            String nutrientName,
            List<String> supplementNames
    ) {
        this.nutrientName = nutrientName;
        this.supplementNames = supplementNames;
        this.duplicateCount = supplementNames.size();
    }

    public String getNutrientName() {
        return nutrientName;
    }

    public List<String> getSupplementNames() {
        return supplementNames;
    }

    public int getDuplicateCount() {
        return duplicateCount;
    }
}