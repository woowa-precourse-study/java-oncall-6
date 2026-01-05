package oncall.controller;

import oncall.domain.Calendar;
import oncall.domain.DayOfWeek;
import oncall.exception.Validator;
import oncall.service.Service;
import oncall.service.dto;

import java.util.List;
import java.util.Locale;
import java.util.function.Supplier;

public class Controller {
    private final InputView inputView;
    private final Service service;
    static final int MAX_RETRY = 10;

    public Controller(Service service) {
        this.inputView = new InputView();
        this.service = service;
    }

    public void run() {
        dto.MonthAndDayofWeek monthAndDayofWeek= readMonthAndDayOfWeek();




    }

    private dto.MonthAndDayofWeek readMonthAndDayOfWeek() {
        return doRetry(() -> {
            List<String> inputs = inputView.readMessage();
            Validator.validateParsedSize(inputs,2);
            Calendar calendar=Calendar.of(Integer.parseInt(inputs.get(0)));
            DayOfWeek dayOfWeek= DayOfWeek.of(inputs.get(1));
            Validator.validateDayOfWeek(inputs.get(0));
            return new dto.MonthAndDayofWeek(calendar,dayOfWeek);
        },"[ERROR] 유효하지 않은 입력 값입니다. 다시 입력해 주세요.");
    }

    private <T> T doRetry(Supplier<T> action, String errorMessage) {
        int retry = 0;
        while (true) {
            try {
                return action.get();
            } catch (IllegalArgumentException e) {
                retry++;
                System.out.println(errorMessage);

                if (retry >= MAX_RETRY) {
                    throw new IllegalStateException("입력 횟수를 초과했습니다.");
                }
            }
        }
    }


}

