package oncall.domain;

import oncall.exception.ErrorMessage;

public record Nickname(String name) {

    public static Nickname of(String name) {
        validateNickName(name);
        return new Nickname(name);
    }

    private static void validateNickName(String name) {
        if (name.length() > 5) {
            throw new IllegalArgumentException(ErrorMessage.NAME_LENGTH_LIMIT_EXCEEDED.getMessage());
        }
    }

    public String getName() {
        return name;
    }
}
