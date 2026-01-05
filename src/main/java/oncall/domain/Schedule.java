package oncall.domain;

import java.time.DayOfWeek;

public record Schedule(int month, int date, String dayOfWeek, String name, boolean isHoliday) {
}
