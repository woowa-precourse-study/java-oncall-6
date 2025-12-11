package oncall.domain;

import oncall.exception.ErrorMessage;

import java.util.*;

public class Order {
    private final List<Nickname> nameOrder;

    public Order(List<Nickname> nameOrder) {
        this.nameOrder = nameOrder;
    }

    public static Order of(List<String> orders) {
        validateUniqueNickname(orders);
        validateWorkersInRange(orders);

        List<Nickname> names = new ArrayList<>();
        for (String order : orders) {
            Nickname name = Nickname.of(order);
            names.add(name);
        }

        return new Order(names);
    }

    private static void validateUniqueNickname(List<String> names) {
        HashSet<String> uniqueNames = new HashSet<>(names);
        if (uniqueNames.size() != names.size()) {
            throw new IllegalArgumentException(ErrorMessage.NOT_UNIQUE_NICKNAME.getMessage());
        }
    }

    private static void validateWorkersInRange(List<String> names) {
        if (names.size() < 5 || names.size() > 35) {
            throw new IllegalArgumentException(ErrorMessage.WORKERS_NOT_IN_RANGE.getMessage());
        }
    }

    public void validateWorkersSame(Order other) {
        HashSet<Nickname> currWorkers = new HashSet<>(this.nameOrder);
        HashSet<Nickname> newWorkers = new HashSet<>(other.nameOrder);

        if (!currWorkers.equals(newWorkers)) {
            throw new IllegalArgumentException(ErrorMessage.WORKERS_NOT_IN_RANGE.getMessage());
        }
    }

    public Deque<Nickname> getNameOrder() {
        return new LinkedList<>(nameOrder);
    }


}
