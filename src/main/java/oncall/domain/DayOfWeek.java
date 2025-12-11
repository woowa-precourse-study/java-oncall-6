package oncall.domain;

import oncall.exception.ErrorMessage;

import java.util.HashMap;
import java.util.Map;

public enum DayOfWeek {
    MON("월", 0),
    TUE("화", 1),
    WED("수", 2),
    THU("목", 3),
    FRI("금", 4),
    SAT("토", 5),
    SUN("일", 6);

    private final String koreanName;
    private final int idx;

    DayOfWeek(String koreanName, int idx) {
        this.koreanName = koreanName;
        this.idx = idx;
    }

    public String getKoreanName() {
        return koreanName;
    }

    public int getIdx() {
        return idx;
    }

    private static final Map<String, DayOfWeek> korToEnum = new HashMap<>();
    private static final Map<Integer, DayOfWeek> indexToEnum = new HashMap<>();

    static {
        for (DayOfWeek dayOfWeek : DayOfWeek.values()) {
            korToEnum.put(dayOfWeek.getKoreanName(), dayOfWeek);
            indexToEnum.put(dayOfWeek.getIdx(), dayOfWeek);
        }
    }

    public static DayOfWeek fromKorean(String korean) {
        DayOfWeek result = korToEnum.get(korean);
        if (result == null) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_ENUM.getMessage());
        }
        return result;
    }

    public static DayOfWeek fromIdx(int idx) {
        DayOfWeek result = indexToEnum.get(idx);
        if (result == null) {
            throw new IllegalArgumentException(ErrorMessage.INVALID_ENUM.getMessage());
        }
        return result;
    }


}
