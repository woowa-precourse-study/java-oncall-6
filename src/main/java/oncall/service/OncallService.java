package oncall.service;

import oncall.domain.Calendar;
import oncall.domain.DayOfWeek;
import oncall.domain.Nickname;
import oncall.domain.Order;

import java.util.*;

public class OncallService {

    public OncallResponseDto.Orders doAssignment(List<String> date, Order weekdayOrders, Order holidayOrders) {
        int dayOfWeekIdx = DayOfWeek.fromKorean(date.get(1)).getIdx();
        // pop 해서 순번 대로 근무시키기
        int month = Integer.parseInt(date.get(0));
        Calendar calendar = Calendar.fromMonth(month);
        Deque<Nickname> weekdayOrder = weekdayOrders.getNameOrder();
        Deque<Nickname> holidayOrder = holidayOrders.getNameOrder();

        Integer day = calendar.getLastDate();
        Nickname dayWorker = null;
        String currentDay = "";
        OncallResponseDto.Orders response = new OncallResponseDto.Orders(month);
        for (int i = 1; i <= day; i++) {
            if (dayOfWeekIdx >= 7) {
                dayOfWeekIdx = dayOfWeekIdx % 7;
            }
            currentDay = DayOfWeek.fromIdx(dayOfWeekIdx).getKoreanName();

            // 휴일인지 체크
            if (calendar.isPublicHoliday(i)) {
                dayWorker = holidayOrder.pollFirst();
                holidayOrder.offerLast(dayWorker);
                if (dayOfWeekIdx <= 4) {
                    currentDay = currentDay + ("(휴일)");
                }
            } else {
                if (dayOfWeekIdx >= 5) {
                    dayWorker = holidayOrder.pollFirst();
                    holidayOrder.offerLast(dayWorker);
                } else if (dayOfWeekIdx <= 4) {
                    dayWorker = weekdayOrder.pollFirst();
                    weekdayOrder.offerLast(dayWorker);
                }
            }

            response.addOrder(i, currentDay, dayWorker.getName());
            dayOfWeekIdx++;
        }
        return response;
    }

    public Order getOrders(List<String> orders) {
        return Order.of(orders);
    }

}
