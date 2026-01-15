package oncall.domain;

import java.util.List;

public enum Calendar {
    JANUARY(1, 31, List.of(1)),
    FEBRUARY(2, 28, List.of()),
    MARCH(3, 31, List.of(1)),
    APRIL(4, 30, List.of()),
    MAY(5, 31, List.of(5)),
    JUNE(6, 30, List.of(6)),
    JULY(7, 31, List.of()),
    AUGUST(8, 31, List.of(15)),
    SEPTEMBER(9, 30, List.of()),
    OCTOBER(10, 31, List.of(3, 9)),
    NOVEMBER(11, 30, List.of()),
    DECEMBER(12, 31, List.of(25));

    private final int month;
    private final int lastDate;
    private final List<Integer> holidays;

    Calendar(int month, int lastDate, List<Integer> holidays) {
        this.month = month;
        this.lastDate = lastDate;
        this.holidays = holidays;
    }

    public static Calendar of(int i) {
        for (Calendar calendar : Calendar.values()) {
            if (calendar.month == i) {
                return calendar;
            }
        }
        throw new IllegalArgumentException("해당 월이 존재하지 않습니다.");
    }

    public int getLastDate() {
        return lastDate;
    }

    public int getMonth() {
        return month;
    }

    public boolean isHoliday(int date) {
        return holidays.contains(date);
    }

}
