package oncall.controller;

import camp.nextstep.edu.missionutils.Console;
import oncall.exception.Validator;

import java.util.List;

public class InputView {
    public static final String REQUEST_DATE_AND_DAY = "비상 근무를 배정할 월과 시작 요일을 입력하세요>";
    public static final String REQUEST_WEEKDAY_WORK_ORDER = "평일 비상 근무 순번대로 사원 닉네임을 입력하세요>";
    public static final String REQUEST_HOLIDAY_WORK_ORDER = "휴일 비상 근무 순번대로 사원 닉네임을 입력하세요>";

    List<String> readDate() {
        System.out.println(REQUEST_DATE_AND_DAY);
        String input = Console.readLine();
        Validator.validateNotEmpty(input);
        List<String> date = List.of(input.split(","));
        Validator.validateMonthForm(date);
        Validator.validateWeekOfDayForm(date);
        return date;
    }

    List<String> readWeekDayOrder() {
        System.out.println(REQUEST_WEEKDAY_WORK_ORDER);
        String input = Console.readLine();
        Validator.validateNotEmpty(input);
        List<String> weekDayOrders = List.of(input.split(","));
//        Validator.validateNickNames(weekDayOrders);
//        Validator.validateUniqueNickname(weekDayOrders);
//        Validator.validateWorkersInRange(weekDayOrders);
        return weekDayOrders;
    }

    List<String> readHolidayOrder() {
        System.out.println(REQUEST_HOLIDAY_WORK_ORDER);
        String input = Console.readLine();
        Validator.validateNotEmpty(input);
        List<String> holidayOrders = List.of(input.split(","));
//        Validator.validateNickNames(holidayOrders);
//        Validator.validateUniqueNickname(holidayOrders);
//        Validator.validateWorkersInRange(holidayOrders);
        return holidayOrders;
    }

    void printErrorMessage(String message) {
        System.out.println(message);
    }


}
