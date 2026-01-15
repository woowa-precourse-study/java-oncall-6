package oncall.exception;

import java.util.List;
import java.util.Set;

public interface Validator {
    void validate(String input);


    static void validateNotBlank(String input) {
        if (input.isBlank()) {
            throw new IllegalArgumentException("[ERROR] 빈 값은 입력할 수 없습니다.");
        }
    }

    static void validateParsedSize(List<String> inputs,int size) {
        if (inputs.size()!=size) {
            throw new IllegalArgumentException("[ERROR] 파싱한 개수가 다릅니다.");
        }
    }

    static int validateIsNumber(String input) {
        try {
            return Integer.parseInt(input);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("[ERROR] 숫자가 아닙니다.");
        }
    }

    static void validateRange(String input, int min, int max) {
        int value = validateIsNumber(input);
        if (value < min || value > max) {
            throw new IllegalArgumentException("[ERROR] "+min + "부터 " + max + " 사이의 숫자만 입력 가능합니다.");
        }
    }

    static void validateDayOfWeek(String input) {
        if (!Set.of("월","화","수","목","금","토","일").contains(input)) {
            throw new IllegalArgumentException("[ERROR] 입력이 올바르지 않습니다.");
        }
    }

}
