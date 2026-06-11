package pillpocket.service;

import pillpocket.domain.AnalysisResult;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class AnalysisSortService {

    public List<AnalysisResult> sortByStatusPriority(
            List<AnalysisResult> results
    ) {

        List<AnalysisResult> sorted =
                new ArrayList<>(results);

        Collections.sort(
                sorted,
                new Comparator<AnalysisResult>() {

                    @Override
                    public int compare(
                            AnalysisResult a,
                            AnalysisResult b
                    ) {
                        int priorityA =
                                getPriority(a.getStatus());

                        int priorityB =
                                getPriority(b.getStatus());

                        return Integer.compare(
                                priorityA,
                                priorityB
                        );
                    }
                }
        );

        return sorted;
    }

    private int getPriority(String status) {

        if (status.equals("과다")) {
            return 1;
        }

        if (status.equals("부족")) {
            return 2;
        }

        if (status.equals("적정")) {
            return 3;
        }

        return 4;
    }
}