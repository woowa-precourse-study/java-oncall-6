package oncall.domain;

public class Policy {

    public static boolean isHoliday(DayOfWeek dayOfWeek, Calendar calendar, int date) {
        if (dayOfWeek == DayOfWeek.SAT || dayOfWeek == DayOfWeek.SUN) {
            return true;
        }

        if (calendar.isHoliday(date)) {
            return true;
        }
        return false;
    }

    public static boolean canWork(String prev, String now) {
        return (!prev.equals(now));
    }


}
