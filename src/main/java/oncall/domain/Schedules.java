package oncall.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Schedules {
    private final List<Schedule> schedules = new ArrayList<>();

    public List<Schedule> getSchedules() {
        return Collections.unmodifiableList(schedules);
    }

    public void add(Schedule schedule) {
        schedules.add(schedule);
    }

    public String getLastAssignedWorker() {
        if (schedules.isEmpty()) {
            return "";
        }
        return schedules.getLast().name();
    }

}
