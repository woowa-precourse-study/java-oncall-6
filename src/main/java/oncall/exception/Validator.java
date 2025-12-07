package oncall.exception;

import java.util.HashSet;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Validator {

    public static void validateNotEmpty(String message) {
        if (message == null || message.isBlank()) {
            throw new IllegalArgumentException(ErrorMessage.NOT_EMPTY_VALUE.getMessage());
        }
    }

    public static int checkIntegerValue(String message) {
        try {
            return Integer.parseInt(message);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.NOT_INTEGER_FORMAT.getMessage());
        }
    }

    public static void validateMonthForm(List<String> date) {
        int month = checkIntegerValue(date.get(0));
        if (month < 1 || month > 12) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_MONTH_RANGE.getMessage());
        }
    }

    public static void validateWeekOfDayForm(List<String> date) {
        List<String> dayOfWeek = List.of("월", "화", "수", "목", "금", "토", "일");
        if (!dayOfWeek.contains(date.get(1))) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_WEEKOFDAY_RANGE.getMessage());
        }
    }

    public static void validateNickNames(List<String> names) {
        for (String name : names) {
            if (name.length() > 5) {
                throw new IllegalArgumentException(ErrorMessage.NAME_LENGTH_LIMIT_EXCEEDED.getMessage());
            }
        }
    }

    public static void validateUniqueNickname(List<String> names) {
        HashSet<String> uniqueNames = new HashSet<>(names);
        if (uniqueNames.size() != names.size()) {
            throw new IllegalArgumentException(ErrorMessage.NOT_UNIQUE_NICKNAME.getMessage());
        }
    }

    public static void validateWorkersInRange(List<String> names) {
        if (names.size() < 5 || names.size() > 35) {
            throw new IllegalArgumentException(ErrorMessage.WORKERS_NOT_IN_RANGE.getMessage());
        }
    }

    public static void validateWorkersSame(List<String> weekdayNames, List<String> holidayNames) {
        HashSet<String> uniqueWeekDayNames = new HashSet<>(weekdayNames);
        HashSet<String> uniqueHolidayNames = new HashSet<>(holidayNames);

        if (!uniqueWeekDayNames.equals(uniqueHolidayNames)) {
            throw new IllegalArgumentException(ErrorMessage.WORKERS_NOT_IN_RANGE.getMessage());
        }
    }


}
