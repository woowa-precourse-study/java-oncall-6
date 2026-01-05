package oncall.domain;

public enum DayOfWeek {
    MON("월"), TUE("화"), WED("수"), THU("목"), FRI("금"), SAT("토"), SUN("일");

    private final String korName;

    DayOfWeek(String korName) {
        this.korName = korName;
    }

    public static DayOfWeek of(String name) {
        for (DayOfWeek dayOfWeek:DayOfWeek.values()){
            if (dayOfWeek.korName.equals(name)){
                return dayOfWeek;
            }
        }
        throw new IllegalArgumentException("해당 요일이 존재하지 않습니다.");
    }

    public String getKorName() {
        return korName;
    }
}
