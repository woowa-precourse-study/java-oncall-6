package oncall.domain;

import oncall.exception.ErrorMessage;

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public enum Calendar {
    JAN(1, 31, Set.of(1)),
    FEB(2, 28, Set.of()),
    MAR(3, 31, Set.of(1)),
    APR(4, 30, Set.of()),
    MAY(5, 31, Set.of(5)),
    JUN(6, 30, Set.of(6)),
    JUL(7, 31, Set.of()),
    AUG(8, 31, Set.of(15)),
    SEP(9, 30, Set.of()),
    OCT(10, 31, Set.of(3, 9)),
    NOV(11, 30, Set.of()),
    DEC(12, 31, Set.of(25));

    private final int month;
    private final int lastDate;
    private final Set<Integer> publicHoliday;

    Calendar(int month, int lastDate, Set<Integer> publicHoliday) {
        this.month = month;
        this.lastDate = lastDate;
        this.publicHoliday = publicHoliday;
    }

    public int getMonth() {
        return month;
    }

    public int getLastDate() {
        return lastDate;
    }

    public Set<Integer> getPublicHoliday() {
        return publicHoliday;
    }

    public boolean isPublicHoliday(int day) {
        if (publicHoliday.contains(day)) {
            return true;
        }
        return false;
    }

    private static final Map<Integer, Calendar> monthToEnum = new HashMap<>();

    static {
        for (Calendar calendar : Calendar.values()) {
            monthToEnum.put(calendar.month, calendar);
        }
    }

    public static Calendar fromMonth(int month) {
        Calendar result = monthToEnum.get(month);
        if (result == null) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_ENUM.getMessage());
        }
        return result;
    }


}
