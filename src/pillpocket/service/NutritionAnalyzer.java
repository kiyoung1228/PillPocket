package pillpocket.service;

import pillpocket.domain.*;
import pillpocket.repository.NutrientStandardRepository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class NutritionAnalyzer {

    private NutrientStandardRepository repository;

    public NutritionAnalyzer(
            NutrientStandardRepository repository
    ) {
        this.repository = repository;
    }

    public List<AnalysisResult> analyzePlannedIntake(
            UserProfile user,
            List<Supplement> supplements
    ) {
        return analyze(user, supplements, false);
    }

    public List<AnalysisResult> analyzeTakenToday(
            UserProfile user,
            List<Supplement> supplements
    ) {
        return analyze(user, supplements, true);
    }

    private List<AnalysisResult> analyze(
            UserProfile user,
            List<Supplement> supplements,
            boolean onlyTakenToday
    ) {
        Map<String, Double> totalAmounts =
                new HashMap<>();

        Map<String, String> units =
                new HashMap<>();

        // 영양제에 들어있는 성분을 이름 기준 합산
        for (int i = 0; i < supplements.size(); i++) {

            Supplement supplement =
                    supplements.get(i);

            if (onlyTakenToday && !supplement.hasTakenToday()) {
                continue;
            }

            List<Nutrient> nutrients =
                    supplement.getNutrients();

            for (int j = 0; j < nutrients.size(); j++) {

                Nutrient nutrient =
                        nutrients.get(j);

                String nutrientName =
                        nutrient.getName();

                double amount =
                        nutrient.getAmount()
                                * supplement.getPillsPerTime()
                                * supplement.getTimesPerDay();

                double beforeAmount = 0;

                if (totalAmounts.containsKey(nutrientName)) {
                    beforeAmount =
                            totalAmounts.get(nutrientName);
                }

                totalAmounts.put(
                        nutrientName,
                        beforeAmount + amount
                );

                units.put(
                        nutrientName,
                        nutrient.getUnit()
                );
            }
        }

        List<AnalysisResult> results =
                new ArrayList<>();

        // 합산된 성분을 기준표와 비교
        for (String nutrientName : totalAmounts.keySet()) {

            Optional<NutrientStandard> optional =
                    repository.findBy(
                            nutrientName,
                            user.getGender(),
                            user.getAgeGroup()
                    );

            if (optional.isEmpty()) {
                continue;
            }

            NutrientStandard standard =
                    optional.get();

            double totalAmount =
                    totalAmounts.get(nutrientName);

            double recommendedAmount =
                    standard.getRecommendedAmount();

            double upperLimit =
                    standard.getUpperLimit();

            String status =
                    judgeStatus(
                            totalAmount,
                            recommendedAmount,
                            upperLimit
                    );

            double recommendedRate =
                    calculateRecommendedRate(
                            totalAmount,
                            recommendedAmount
                    );

            double upperRate =
                    calculateUpperRate(
                            totalAmount,
                            upperLimit
                    );

            double progressRate =
                    calculateProgressRate(
                            totalAmount,
                            recommendedAmount,
                            upperLimit
                    );

            AnalysisResult result =
                    new AnalysisResult(
                            nutrientName,
                            totalAmount,
                            recommendedAmount,
                            upperLimit,
                            units.get(nutrientName),
                            status,
                            recommendedRate,
                            upperRate,
                            progressRate
                    );

            results.add(result);
        }

        return results;
    }

    private String judgeStatus(
            double totalAmount,
            double recommendedAmount,
            double upperLimit
    ) {
        if (totalAmount < recommendedAmount) {
            return "부족";
        }

        if (upperLimit != -1) {
            if (totalAmount > upperLimit) {
                return "과다";
            }
        }

        return "적정";
    }

    private double calculateRecommendedRate(
            double totalAmount,
            double recommendedAmount
    ) {
        if (recommendedAmount <= 0) {
            return 0;
        }

        return totalAmount / recommendedAmount * 100;
    }

    private double calculateUpperRate(
            double totalAmount,
            double upperLimit
    ) {
        if (upperLimit == -1 || upperLimit <= 0) {
            return -1;
        }

        return totalAmount / upperLimit * 100;
    }

    private double calculateProgressRate(
            double totalAmount,
            double recommendedAmount,
            double upperLimit
    ) {
        double rate;

        if (upperLimit != -1 && upperLimit > 0) {
            rate =
                    totalAmount / upperLimit * 100;
        } else {
            rate =
                    totalAmount / recommendedAmount * 100;
        }

        if (rate > 100) {
            rate = 100;
        }

        return rate;
    }
}