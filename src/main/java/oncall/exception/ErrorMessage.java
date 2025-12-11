package oncall.exception;

public enum ErrorMessage {

    INVLAID_DATE_FORMAT("유효하지 않은 입력 값입니다. 다시 입력해 주세요."),
    NOT_EMPTY_VALUE("입력이 비어있습니다.(공백도 빈값으로 봄)"),
    NOT_INTEGER_FORMAT("숫자 형식이 아닙니다."),
    INVALID_MONTH_RANGE("월은 1-12 사이 숫자이다"),
    INVALID_WEEKOFDAY_RANGE("요일은 (일, 월, 화, 수, 목, 금, 토) 중 하나여야한다."),
    INPUT_LIMIT_EXCEEDED("입력 횟수를 초과했습니다."),
    NAME_LENGTH_LIMIT_EXCEEDED("5글자 이하의 닉네임이어야한다."),
    NOT_UNIQUE_NICKNAME("중복된 이름이 나올 수 없다."),
    WORKERS_NOT_IN_RANGE("근무자 수는 5명 이상 35명 이하이다."),
    INVALID_ENUM("해당 enum 값이 존재하지 않습니다.");
    private final String message;
    private static final String prefix_message = "[ERROR] ";

    ErrorMessage(String message) {
        this.message = message;
    }

    public String getMessage() {
        return prefix_message + message;
    }

}
