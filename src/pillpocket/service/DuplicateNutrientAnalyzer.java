package pillpocket.service;

import pillpocket.domain.DuplicateNutrientResult;
import pillpocket.domain.Nutrient;
import pillpocket.domain.Supplement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DuplicateNutrientAnalyzer {

    public List<DuplicateNutrientResult> analyzeDuplicates(
            List<Supplement> supplements
    ) {

        Map<String, List<String>> nutrientToSupplements =
                new HashMap<>();

        // 어떤 영양제에 어떤 성분이 들어있는지 저장
        for (int i = 0; i < supplements.size(); i++) {

            Supplement supplement =
                    supplements.get(i);

            List<Nutrient> nutrients =
                    supplement.getNutrients();

            for (int j = 0; j < nutrients.size(); j++) {

                Nutrient nutrient =
                        nutrients.get(j);

                String nutrientName =
                        nutrient.getName();

                if (!nutrientToSupplements.containsKey(nutrientName)) {

                    nutrientToSupplements.put(
                            nutrientName,
                            new ArrayList<>()
                    );
                }

                nutrientToSupplements.get(nutrientName)
                        .add(supplement.getName());
            }
        }

        List<DuplicateNutrientResult> results =
                new ArrayList<>();

        // 2개 이상의 영양제에 포함된 성분 찾기
        for (String nutrientName : nutrientToSupplements.keySet()) {

            List<String> supplementNames =
                    nutrientToSupplements.get(nutrientName);

            if (supplementNames.size() >= 2) {

                DuplicateNutrientResult result =
                        new DuplicateNutrientResult(
                                nutrientName,
                                supplementNames
                        );

                results.add(result);
            }
        }

        return results;
    }
}