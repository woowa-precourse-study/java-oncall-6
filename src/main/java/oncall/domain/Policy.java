package oncall.domain;

import java.time.DayOfWeek;

public class Policy {

    public static boolean isHoliday(DayOfWeek dayOfWeek, Calendar calendar, int date){
        if (dayOfWeek == DayOfWeek.SATURDAY || dayOfWeek == DayOfWeek.SUNDAY){
            return true;
        }

        if (calendar.isHoliday(date)){
            return true;
        }
        return false;
    }


}
