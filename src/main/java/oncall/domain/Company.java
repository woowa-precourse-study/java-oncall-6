package oncall.domain;

import java.time.LocalDate;

public class Company {
    private final WorkerGroup weekday;
    private final WorkerGroup holiday;

    public Company(WorkerGroup weekday, WorkerGroup holiday) {
        this.weekday = weekday;
        this.holiday = holiday;
    }

    public void validateWorkers(){
        // TODO : 평일과 휴일 총 근무자는 서로 같아야합니다.
    }

    public WorkerGroup getWeekday() {
        return weekday;
    }

    public WorkerGroup getHoliday() {
        return holiday;
    }



}
