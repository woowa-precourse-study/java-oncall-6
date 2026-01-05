package oncall.domain;

public record Schedule(int date, String dayOfWeek, String name, boolean isHoliday) {
}
