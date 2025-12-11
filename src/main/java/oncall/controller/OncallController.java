package oncall.controller;

import oncall.domain.Order;
import oncall.exception.ErrorMessage;
import oncall.service.OncallResponseDto;
import oncall.service.OncallService;

import java.util.List;
import java.util.NoSuchElementException;

public class OncallController {
    private final InputView inputView;
    private final OncallService oncallService;

    public OncallController(OncallService oncallService) {
        this.inputView = new InputView();
        this.oncallService = oncallService;
    }

    public void startOncall() {
        List<String> date = getValidateDate();
        if (date == null) {
            inputView.printErrorMessage(ErrorMessage.INPUT_LIMIT_EXCEEDED.getMessage());
            return;
        }

        List<Order> orders = getValidateOrder();
        if (orders == null) {
            inputView.printErrorMessage(ErrorMessage.INPUT_LIMIT_EXCEEDED.getMessage());
            return;
        }
        OncallResponseDto.Orders response = oncallService.doAssignment(date, orders.get(0), orders.get(1));
        OutputView.printOrder(response);
    }

    public List<String> getValidateDate() {
        int count = 0;
        while (count <= 10) {
            try {
                return inputView.readDate();
            } catch (NoSuchElementException | IllegalArgumentException e) {
                inputView.printErrorMessage(ErrorMessage.INVLAID_DATE_FORMAT.getMessage());
                count++;
            }
        }
        return null;
    }

    public List<Order> getValidateOrder() {
        int count = 0;
        while (count <= 10) {
            try {
                Order weekdayOrders = oncallService.getOrders(inputView.readWeekDayOrder());
                Order holidayOrders = oncallService.getOrders(inputView.readHolidayOrder());
                weekdayOrders.validateWorkersSame(holidayOrders);
                return List.of(weekdayOrders, holidayOrders);
            } catch (NoSuchElementException | IllegalArgumentException e) {
                inputView.printErrorMessage(ErrorMessage.INVLAID_DATE_FORMAT.getMessage());
                count++;
            }
        }
        return null;
    }


}
