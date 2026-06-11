
package pillpocket.service;

import pillpocket.domain.Supplement;

import java.time.LocalDate;
import java.util.List;

public class DailyResetService {

    public boolean isNewDay(LocalDate lastUsedDate) {
        return !LocalDate.now().equals(lastUsedDate);
    }

    public List<Supplement> resetIfNewDay(
            List<Supplement> supplements,
            LocalDate lastUsedDate
    ) {
        if (isNewDay(lastUsedDate)) {
            return supplements;
        }

        return supplements;
    }
}