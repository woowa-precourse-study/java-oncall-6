package oncall.domain;

import java.time.DayOfWeek;

public record Schedule(int month, int date, DayOfWeek dayOfWeek, String name, boolean isHoliday) {
}
