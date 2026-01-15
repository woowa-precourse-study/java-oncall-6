package oncall.controller;

import camp.nextstep.edu.missionutils.Console;
import oncall.exception.Validator;
import oncall.utils.Parser;

import java.util.List;
import java.util.NoSuchElementException;

public class InputView {

    public List<String> readMessage() {
        System.out.println("비상 근무를 배정할 월과 시작 요일을 입력하세요>");
        String input = readInput(List.of(
                Validator::validateNotBlank
        ));
        return Parser.splitBy(input, ",");
    }

    public List<String> readWeekdayWorker() {
        System.out.print("\n평일 비상 근무 순번대로 사원 닉네임을 입력하세요>");
        String input = readInput(List.of(
                Validator::validateNotBlank
        ));
        return Parser.splitBy(input, ",");
    }

    public List<String> readHolidayWorker() {
        System.out.println("\n휴일 비상 근무 순번대로 사원 닉네임을 입력하세요> ");
        String input = readInput(List.of(
                Validator::validateNotBlank
        ));
        return Parser.splitBy(input, ",");
    }

    private String readInput(List<Validator> validators) {
        try {
            String input = Console.readLine().trim();
            for (Validator v : validators) {
                v.validate(input);
            }
            return input;
        } catch (NoSuchElementException e) {
            throw new IllegalArgumentException("입력이 비어있습니다.");
        }

    }
}