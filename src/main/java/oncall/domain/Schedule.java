package oncall.domain;

public record Schedule(int month, int date, String dayOfWeek, String name, boolean isHoliday) {
}
