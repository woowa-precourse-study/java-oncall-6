package oncall.controller;

import oncall.domain.*;
import oncall.exception.Validator;
import oncall.service.Service;
import oncall.service.dto;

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
        dto.MonthAndDayofWeek monthAndDayofWeek = doRetry(() -> {
            List<String> inputs = inputView.readMessage();
            Validator.validateParsedSize(inputs,2);
            Calendar calendar=Calendar.of(Integer.parseInt(inputs.get(0)));
            DayOfWeek dayOfWeek= DayOfWeek.of(inputs.get(1));
            return new dto.MonthAndDayofWeek(calendar,dayOfWeek);
        },"[ERROR] 유효하지 않은 입력 값입니다. 다시 입력해 주세요.");

        Calendar calendar=monthAndDayofWeek.calendar();
        DayOfWeek dayOfWeek=monthAndDayofWeek.dayOfWeek();

        Company company = doRetry(() ->
                {
                    WorkerGroup weekDay=getWeekDay();
                    WorkerGroup holiday=getHoliDay();
                    return new Company(weekDay,holiday);
                },
                "[ERROR] 유효하지 않은 입력입니다. 다시 입력해 주세요."
        );

        Schedules schedules=new Schedules();
        int month = calendar.getMonth();
        for (int i=1; i<calendar.getLastDate(); i++){
            if (Policy.isHoliday(dayOfWeek, calendar, i)){
                Worker worker=company.getHoliday().assignWorker(schedules.getLastAssignedWorker());
                schedules.add(new Schedule(month,i,dayOfWeek.getKorName(),worker.getName(),true));
                dayOfWeek=dayOfWeek.getNext();
                continue;
            }
            dayOfWeek=dayOfWeek.getNext();
            Worker worker=company.getHoliday().assignWorker(schedules.getLastAssignedWorker());
            schedules.add(new Schedule(month,i,dayOfWeek.getKorName(),worker.getName(),false));
        }

        OutputView.printResult(schedules.getSchedules());

    }

//    private dto.MonthAndDayofWeek getMonthAndDayOfWeek() {
//        return doRetry(() -> {
//            List<String> inputs = inputView.readMessage();
//            Validator.validateParsedSize(inputs,2);
//            Calendar calendar=Calendar.of(Integer.parseInt(inputs.get(0)));
//            DayOfWeek dayOfWeek= DayOfWeek.of(inputs.get(1));
//            Validator.validateDayOfWeek(inputs.get(0));
//            return new dto.MonthAndDayofWeek(calendar,dayOfWeek);
//        },"[ERROR] 유효하지 않은 입력 값입니다. 다시 입력해 주세요.");
//    }

    public WorkerGroup getWeekDay() {
        WorkerGroup workerGroup=new WorkerGroup();
        List<String> names = inputView.readWeekdayWorker();
        for (String name:names){
            workerGroup.add(new Worker(name));
        }
        workerGroup.validateWorkers();
        workerGroup.validateNameIsUnique();
        return workerGroup;
    }

    public WorkerGroup getHoliDay() {
        WorkerGroup workerGroup=new WorkerGroup();
        List<String> names = inputView.readHolidayWorker();
        for (String name:names){
            workerGroup.add(new Worker(name));
        }
        workerGroup.validateWorkers();
        workerGroup.validateNameIsUnique();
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

