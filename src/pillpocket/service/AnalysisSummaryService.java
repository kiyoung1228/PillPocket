package pillpocket.service;

import pillpocket.domain.AnalysisResult;
import pillpocket.domain.AnalysisSummary;

import java.util.List;

public class AnalysisSummaryService {

    public AnalysisSummary summarize(
            List<AnalysisResult> results
    ) {

        int lackCount = 0;
        int normalCount = 0;
        int overdoseCount = 0;

        for (int i = 0; i < results.size(); i++) {

            AnalysisResult result =
                    results.get(i);

            if (result.getStatus().equals("부족")) {
                lackCount++;
            }
            else if (result.getStatus().equals("적정")) {
                normalCount++;
            }
            else if (result.getStatus().equals("과다")) {
                overdoseCount++;
            }
        }

        AnalysisSummary summary =
                new AnalysisSummary(
                        results.size(),
                        lackCount,
                        normalCount,
                        overdoseCount
                );

        return summary;
    }
}