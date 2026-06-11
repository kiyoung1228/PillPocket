package pillpocket.service;

import pillpocket.domain.AnalysisResult;
import pillpocket.domain.WarningMessage;

import java.util.ArrayList;
import java.util.List;

public class WarningAnalyzer {

    public List<WarningMessage> analyzeWarnings(
            List<AnalysisResult> results
    ) {

        List<WarningMessage> warnings =
                new ArrayList<>();

        for (int i = 0; i < results.size(); i++) {

            AnalysisResult result =
                    results.get(i);

            String nutrientName =
                    result.getNutrientName();

            String status =
                    result.getStatus();

            if (status.equals("부족")) {

                WarningMessage warning =
                        new WarningMessage(
                                nutrientName,
                                nutrientName + " 섭취량이 부족합니다.",
                                "LOW"
                        );

                warnings.add(warning);
            }

            if (status.equals("과다")) {

                WarningMessage warning =
                        new WarningMessage(
                                nutrientName,
                                nutrientName + " 섭취량이 상한섭취량을 초과했습니다.",
                                "HIGH"
                        );

                warnings.add(warning);
            }
        }

        return warnings;
    }
}