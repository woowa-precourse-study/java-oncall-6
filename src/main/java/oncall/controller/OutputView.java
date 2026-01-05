package oncall.controller;


import oncall.domain.Schedule;

import java.util.List;
import java.util.Set;

public class OutputView {
    public static void printResult(List<Schedule> schedule) {
        for (Schedule sch : schedule) {
            String holiday = (sch.isHoliday() && (!Set.of("토", "일").contains(sch.dayOfWeek()))) ? "(휴일)" : "";
            System.out.printf("%d월 %d일 %s%s %s\n",
                    sch.month(), sch.date(), sch.dayOfWeek(), holiday, sch.name());
        }

    }
}
