package oncall.service;

import oncall.domain.Calendar;
import oncall.domain.DayOfWeek;
import oncall.domain.Schedule;

import java.util.List;


public class dto {
    public record MonthAndDayofWeek(Calendar calendar, DayOfWeek dayOfWeek) {
    }

    public record ScheduleResult(int month, List<Schedule> schedules) {
    }
}
