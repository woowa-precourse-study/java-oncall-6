package oncall.service;

import oncall.domain.*;

import java.util.List;

public class Service {

    public Schedules getSchedules(Calendar calendar, DayOfWeek dayOfWeek, Company company) {
        Schedules schedules = new Schedules();
        int month = calendar.getMonth();

        for (int i = 1; i <= calendar.getLastDate(); i++) {
            if (Policy.isHoliday(dayOfWeek, calendar, i)) {
                Worker worker = company.getHoliday().assignWorker(schedules.getLastAssignedWorker());
                schedules.add(new Schedule(month, i, dayOfWeek.getKorName(), worker.getName(), true));
                dayOfWeek = dayOfWeek.getNext();
                continue;
            }
            Worker worker = company.getWeekday().assignWorker(schedules.getLastAssignedWorker());
            schedules.add(new Schedule(month, i, dayOfWeek.getKorName(), worker.getName(), false));
            dayOfWeek = dayOfWeek.getNext();
        }
        return schedules;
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
