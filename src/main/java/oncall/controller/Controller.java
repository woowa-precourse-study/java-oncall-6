package oncall.controller;

import oncall.domain.*;
import oncall.exception.Validator;
import oncall.service.Service;
import oncall.service.dto;
import oncall.service.dto.MonthAndDayofWeek;

import java.util.List;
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
        MonthAndDayofWeek monthAndDayofWeek = doRetry(() ->
        {
            List<String> inputs = inputView.readMessage();
            Validator.validateParsedSize(inputs, 2);
            Calendar calendar = Calendar.of(Integer.parseInt(inputs.get(0)));
            DayOfWeek dayOfWeek = DayOfWeek.of(inputs.get(1));
            return new MonthAndDayofWeek(calendar, dayOfWeek);
        }, "[ERROR] 유효하지 않은 입력 값입니다. 다시 입력해 주세요.");

        Calendar calendar = monthAndDayofWeek.calendar();
        DayOfWeek dayOfWeek = monthAndDayofWeek.dayOfWeek();

        Company company = doRetry(() ->
                {
                    WorkerGroup weekDay = getWeekDay();
                    WorkerGroup holiday = getHoliDay();
                    return new Company(weekDay, holiday);
                },
                "[ERROR] 유효하지 않은 입력입니다. 다시 입력해 주세요."
        );

        dto.ScheduleResult schedules = service.getSchedules(calendar, dayOfWeek, company);
        OutputView.printResult(schedules);

    }

    public WorkerGroup getWeekDay() {
        List<String> names = inputView.readWeekdayWorker();
        WorkerGroup workerGroup = service.getWorkerGroup(names);
        return workerGroup;
    }

    public WorkerGroup getHoliDay() {
        List<String> names = inputView.readHolidayWorker();
        WorkerGroup workerGroup = service.getWorkerGroup(names);
        return workerGroup;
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

