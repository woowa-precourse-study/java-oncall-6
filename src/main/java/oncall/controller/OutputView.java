package oncall.controller;


import oncall.domain.Schedule;
import oncall.service.dto;

import java.util.List;
import java.util.Set;

public class OutputView {
    public static void printResult(dto.ScheduleResult result) {

        for (Schedule sch : result.schedules()) {
            String holiday = (sch.isHoliday() && (!Set.of("토", "일").contains(sch.dayOfWeek()))) ? "(휴일)" : "";
            System.out.printf("%d월 %d일 %s%s %s\n",
                    result.month(), sch.date(), sch.dayOfWeek(), holiday, sch.name());
        }

    }
}
