package oncall.domain;

import oncall.exception.ErrorMessage;

public class Nickname {
    private final String name;

    public Nickname(String name) {
        this.name = name;
    }

    public static Nickname of(String name) {
        validateNickName(name);
        return new Nickname(name);
    }

    private static void validateNickName(String name) {
        if (name.length() > 5) {
            throw new IllegalArgumentException(ErrorMessage.NAME_LENGTH_LIMIT_EXCEEDED.getMessage());
        }
    }
}
