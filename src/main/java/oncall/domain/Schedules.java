package oncall.domain;

import java.util.ArrayList;
import java.util.List;

public class Schedules {
    private final List<Schedule> schedules=new ArrayList<>();

    public List<Schedule> getSchedules() {
        return schedules;
    }

    public void add(Schedule schedule){
        schedules.add(schedule);
    }
    public String getLastAssignedWorker(){
        return schedules.getLast().name();
    }
}
