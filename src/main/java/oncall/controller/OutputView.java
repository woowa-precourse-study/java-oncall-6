package oncall.controller;

import oncall.service.OncallResponseDto;

public class OutputView {

    public static void printOrder(OncallResponseDto.Orders orders) {
        int month=orders.getMonth();
        for (OncallResponseDto.CurrOrder order : orders.getOrders()){
            System.out.println(String.format("%d월 %d일 %s %s",month,order.getDate(),order.getWeekOfDay(),order.getName()));
        }

    }

}
