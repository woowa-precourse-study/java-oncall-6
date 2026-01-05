package oncall.domain;

import java.time.LocalDate;

public class Company {
    private final WorkerGroup weekday;
    private final WorkerGroup holiday;

    public Company(WorkerGroup weekday, WorkerGroup holiday) {
        this.weekday = weekday;
        this.holiday = holiday;
    }

    public void assignWorker(){

    }
}
