package pillpocket.service;

import pillpocket.domain.IntakeTime;
import pillpocket.domain.ScheduleStatus;
import pillpocket.domain.Supplement;

import java.util.ArrayList;
import java.util.List;

public class ScheduleService {

    public List<ScheduleStatus> getTodaySchedule(
            List<Supplement> supplements
    ) {
        List<ScheduleStatus> schedules = new ArrayList<>();

        for (int i = 0; i < supplements.size(); i++) {

            Supplement supplement = supplements.get(i);
            List<IntakeTime> intakeTimes = supplement.getIntakeTimes();

            for (int j = 0; j < intakeTimes.size(); j++) {

                IntakeTime intakeTime = intakeTimes.get(j);
                boolean taken = supplement.hasTakenToday(intakeTime);

                ScheduleStatus status =
                        new ScheduleStatus(
                                supplement.getName(),
                                intakeTime,
                                taken,
                                createStatusMessage(taken)
                        );

                schedules.add(status);
            }
        }

        return schedules;
    }

    private String createStatusMessage(boolean takenToday) {
        if (takenToday) {
            return "복용 완료";
        }

        return "복용 예정";
    }
}