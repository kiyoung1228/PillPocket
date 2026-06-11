package pillpocket.service;

import pillpocket.domain.Supplement;

import java.util.List;

public class IntakeService {

    public int countTakenToday(List<Supplement> supplements) {
        int count = 0;

        for (Supplement supplement : supplements) {
            if (supplement.hasTakenToday()) {
                count++;
            }
        }

        return count;
    }

    public int countTotalSupplements(List<Supplement> supplements) {
        return supplements.size();
    }

    public double calculateTodayIntakeRate(List<Supplement> supplements) {
        if (supplements.isEmpty()) {
            return 0;
        }

        int takenCount = countTakenToday(supplements);
        int totalCount = countTotalSupplements(supplements);

        return (double) takenCount / totalCount * 100;
    }

    public String getTodayIntakeSummary(List<Supplement> supplements) {
        int takenCount = countTakenToday(supplements);
        int totalCount = countTotalSupplements(supplements);
        double rate = calculateTodayIntakeRate(supplements);

        return "오늘 복용 현황: "
                + takenCount + " / " + totalCount
                + "개 완료 (" + String.format("%.1f", rate) + "%)";
    }
}