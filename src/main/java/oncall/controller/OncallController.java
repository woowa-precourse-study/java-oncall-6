package oncall.controller;

import oncall.exception.ErrorMessage;
import oncall.exception.Validator;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

public class OncallController {
    private final InputView inputView;

    public OncallController() {
        this.inputView = new InputView();
    }

    public void startOncall() {
        List<String> date = getDate();
        int count = 1;
        while (date.isEmpty() && count <= 10) {
            date = getDate();
            count++;
        }

        if (date.isEmpty()) {
            inputView.printErrorMessage(ErrorMessage.INPUT_LIMIT_EXCEEDED.getMessage());
            return;
        }

        List<String> weekdayOrders = getWeekDayOrder();
        count = 1;
        while (weekdayOrders.isEmpty() && count <= 10) {
            weekdayOrders = getWeekDayOrder();
            count++;
        }

        if (weekdayOrders.isEmpty()) {
            inputView.printErrorMessage(ErrorMessage.INPUT_LIMIT_EXCEEDED.getMessage());
            return;
        }

        List<String> holidayOrders = getHolidayOrder(weekdayOrders);
        count = 1;
        while ((holidayOrders.isEmpty() || weekdayOrders.isEmpty()) && count <= 10) {
            weekdayOrders = getWeekDayOrder();
            holidayOrders = getHolidayOrder(weekdayOrders);
            count++;
        }

        if ((holidayOrders.isEmpty() || weekdayOrders.isEmpty())) {
            inputView.printErrorMessage(ErrorMessage.INPUT_LIMIT_EXCEEDED.getMessage());
            return;
        }

    }

    public List<String> getDate() {
        List<String> date = new ArrayList<>();
        try {
            date = inputView.readDate();
        } catch (NoSuchElementException | IllegalArgumentException e) {
            inputView.printErrorMessage(ErrorMessage.INVLAID_DATE_FORMAT.getMessage());
        }
        return date;
    }

    public List<String> getWeekDayOrder() {
        List<String> weekDayOrders = new ArrayList<>();
        try {
            weekDayOrders = inputView.readWeekDayOrder();
        } catch (NoSuchElementException | IllegalArgumentException e) {
            inputView.printErrorMessage(ErrorMessage.INVLAID_DATE_FORMAT.getMessage());
        }
        return weekDayOrders;
    }

    public List<String> getHolidayOrder(List<String> weekdayOrders) {
        List<String> holidayOrders = new ArrayList<>();
        try {
            holidayOrders = inputView.readHolidayOrder();
            Validator.validateWorkersSame(weekdayOrders, holidayOrders);
        } catch (NoSuchElementException | IllegalArgumentException e) {
            inputView.printErrorMessage(ErrorMessage.INVLAID_DATE_FORMAT.getMessage());
        }
        return holidayOrders;
    }


}
