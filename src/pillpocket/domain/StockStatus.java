package pillpocket.domain;

import java.time.LocalDate;

public class StockStatus {

    private String supplementName;
    private int remainingPills;
    private int dailyPills;
    private int daysLeft;
    private LocalDate expectedEmptyDate;
    private LocalDate reorderDate;
    private boolean needReorder;

    public StockStatus(
            String supplementName,
            int remainingPills,
            int dailyPills,
            int daysLeft,
            LocalDate expectedEmptyDate,
            LocalDate reorderDate,
            boolean needReorder
    ) {
        this.supplementName = supplementName;
        this.remainingPills = remainingPills;
        this.dailyPills = dailyPills;
        this.daysLeft = daysLeft;
        this.expectedEmptyDate = expectedEmptyDate;
        this.reorderDate = reorderDate;
        this.needReorder = needReorder;
    }

    public String getSupplementName() {
        return supplementName;
    }

    public int getRemainingPills() {
        return remainingPills;
    }

    public int getDailyPills() {
        return dailyPills;
    }

    public int getDaysLeft() {
        return daysLeft;
    }

    public LocalDate getExpectedEmptyDate() {
        return expectedEmptyDate;
    }

    public LocalDate getReorderDate() {
        return reorderDate;
    }

    public boolean isNeedReorder() {
        return needReorder;
    }
}