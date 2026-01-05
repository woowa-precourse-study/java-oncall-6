package oncall.domain;

import java.util.Collections;
import java.util.List;

public class Company {
    private final WorkerGroup weekday;
    private final WorkerGroup holiday;
    private final Schedules schedules = new Schedules();

    public Company(WorkerGroup weekday, WorkerGroup holiday) {
        this.weekday = weekday;
        this.holiday = holiday;
    }

    public void validateWorkers() {
        // TODO : 평일과 휴일 총 근무자는 서로 같아야합니다.
    }

    public WorkerGroup getWeekday() {
        return weekday;
    }

    public WorkerGroup getHoliday() {
        return holiday;
    }

    public void assginWorker(Calendar calendar, DayOfWeek dayOfWeek, int i) {
        if (calendar.isHoliday(i) || dayOfWeek.isWeekend()) {
            Worker worker = holiday.assignWorker(schedules.getLastAssignedWorker());
            schedules.add(new Schedule(i, dayOfWeek.getKorName(), worker.getName(), true));
            return;
        }
        Worker worker = weekday.assignWorker(schedules.getLastAssignedWorker());
        schedules.add(new Schedule(i, dayOfWeek.getKorName(), worker.getName(), false));
        dayOfWeek = dayOfWeek.getNext();

    }

    public List<Schedule> getSchedules() {
        return Collections.unmodifiableList(schedules.getSchedules());
    }
}
