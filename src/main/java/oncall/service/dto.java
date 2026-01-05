package oncall.service;

import oncall.domain.Calendar;
import oncall.domain.DayOfWeek;


public class dto {
    public record MonthAndDayofWeek(Calendar calendar, DayOfWeek dayOfWeek) {
    }

    ;
}
