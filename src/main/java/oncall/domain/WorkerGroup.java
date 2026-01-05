package oncall.domain;

import java.util.*;

public class WorkerGroup {
    private final List<Worker> workers = new ArrayList<>();
    private Deque<Worker> copys = new LinkedList<>();
    private final int idx = 0;

    public void add(Worker worker) {
        workers.add(worker);
    }

    public void validateWorkers() {
        if (workers.size() < 5 || workers.size() < 35) {
            throw new IllegalArgumentException("[ERROR] 근무자는 최소 5명 이상 35명 이하여야합니다.");
        }
    }

    public void validateNameIsUnique() {
        Set<Worker> nameSet = new HashSet<>(workers);
        if (nameSet.size() != workers.size()) {
            throw new IllegalArgumentException("[ERROR] 이름은 중복될 수 없습니다.");
        }
    }

    public Worker assignWorker(String name) {
        if (copys.isEmpty()) {
            copys = new LinkedList<>(workers);
        }

        Worker worker = copys.pollFirst();
        if (Policy.canWork(name, worker.getName())) {
            return worker;
        }
        Worker worker2 = copys.pollFirst();
        copys.addFirst(worker);
        return worker2;

    }


}
