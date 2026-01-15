package oncall.service;

import oncall.domain.*;

import java.util.List;

public class Service {

    public dto.ScheduleResult getSchedules(Calendar calendar, DayOfWeek dayOfWeek, Company company) {
        int month = calendar.getMonth();
        for (int i = 1; i <= calendar.getLastDate(); i++) {
            company.assginWorker(calendar, dayOfWeek, i);
            dayOfWeek=dayOfWeek.getNext();
        }
        return new dto.ScheduleResult(month, company.getSchedules());
    }



    public WorkerGroup getWorkerGroup(List<String> names) {
        WorkerGroup workerGroup = new WorkerGroup();
        for (String name : names) {
            workerGroup.add(new Worker(name));
        }
        workerGroup.validateWorkers();
        workerGroup.validateNameIsUnique();
        return workerGroup;
    }
}
