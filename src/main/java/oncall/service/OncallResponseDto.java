package oncall.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class OncallResponseDto {
    public static class Orders {

        private final int month;
        private final List<CurrOrder> orders = new ArrayList<>();
        public Orders(int month){
            this.month=month;
        }

        public void addOrder(int date, String weekOfDay, String name) {
            this.orders.add(new CurrOrder(date, weekOfDay, name));
        }

        public int getMonth() {
            return month;
        }

        public List<CurrOrder> getOrders() {
            return Collections.unmodifiableList(orders);
        }
    }

    public static final class CurrOrder {
        private final int date;
        private final String weekOfDay;
        private final String name;

        public CurrOrder(int date, String weekOfDay, String name) {
            this.date = date;
            this.weekOfDay = weekOfDay;
            this.name = name;
        }

        public int getDate() {
            return date;
        }

        public String getWeekOfDay() {
            return weekOfDay;
        }

        public String getName() {
            return name;
        }

    }

}
