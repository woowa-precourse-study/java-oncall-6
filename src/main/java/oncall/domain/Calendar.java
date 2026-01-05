package oncall.domain;

import java.util.List;

public enum Calendar {
    JANUARY(1,31,List.of()),
    FEBUARY(2,28,List.of()),
    MARCH(3,31,List.of()),
    APRIL(4,30,List.of()),
    MAY(5,31,List.of()),
    JUNE(6,31,List.of()),
    JULY(7,31,List.of()),
    AUGUST(8,30,List.of()),
    SEPTEMBER(9,31,List.of()),
    NOVEMBER(10,30,List.of()),
    DECEMBER(11,31,List.of());

    private final int month;
    private final int lastDate;
    private final List<String> holidays;

    Calendar(int month, int lastDate, List<String> holidays) {
        this.month = month;
        this.lastDate = lastDate;
        this.holidays = holidays;
    }

    public static Calendar of(int i){
        for (Calendar calendar:Calendar.values()){
            if (calendar.month==i){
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

    public boolean isHoliday(int date){
        return holidays.contains(date);
    }

}
