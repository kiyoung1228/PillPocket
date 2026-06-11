package pillpocket.service;

import pillpocket.domain.StockStatus;
import pillpocket.domain.Supplement;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class StockService {

    private static final int REORDER_NOTICE_DAYS = 7;

    public StockStatus calculateStockStatus(Supplement supplement) {

        int dailyPills =
                supplement.getDailyPills();

        int remainingPills =
                supplement.getRemainingPills();

        if (dailyPills <= 0) {
            return new StockStatus(
                    supplement.getName(),
                    remainingPills,
                    dailyPills,
                    -1,
                    null,
                    null,
                    false
            );
        }

        int daysLeft =
                remainingPills / dailyPills;

        LocalDate today =
                LocalDate.now();

        LocalDate expectedEmptyDate =
                today.plusDays(daysLeft);

        LocalDate reorderDate =
                expectedEmptyDate.minusDays(REORDER_NOTICE_DAYS);

        boolean needReorder =
                daysLeft <= REORDER_NOTICE_DAYS;

        StockStatus status =
                new StockStatus(
                        supplement.getName(),
                        remainingPills,
                        dailyPills,
                        daysLeft,
                        expectedEmptyDate,
                        reorderDate,
                        needReorder
                );

        return status;
    }

    public List<StockStatus> calculateAll(List<Supplement> supplements) {

        List<StockStatus> result =
                new ArrayList<>();

        for (int i = 0; i < supplements.size(); i++) {

            Supplement supplement =
                    supplements.get(i);

            StockStatus status =
                    calculateStockStatus(supplement);

            result.add(status);
        }

        return result;
    }

    public String getReorderMessage(StockStatus status) {

        if (!status.isNeedReorder()) {
            return "";
        }

        String message =
                status.getSupplementName()
                        + " 재구매가 필요합니다. 예상 소진일까지 "
                        + status.getDaysLeft()
                        + "일 남았습니다.";

        return message;
    }
}