package oncall.domain;

public enum DayOfWeek {
    MON("월", 1), TUE("화", 2), WED("수", 3), THU("목", 4), FRI("금", 5), SAT("토", 6), SUN("일", 7);

    private final String korName;
    private final int number;

    DayOfWeek(String korName, int number) {
        this.korName = korName;
        this.number = number;
    }

    public static DayOfWeek of(String name) {
        for (DayOfWeek dayOfWeek : DayOfWeek.values()) {
            if (dayOfWeek.korName.equals(name)) {
                return dayOfWeek;
            }
        }
        throw new IllegalArgumentException("해당 요일이 존재하지 않습니다.");
    }

    public String getKorName() {
        return korName;
    }

    public boolean isWeekend(){
        return this == SAT || this == DayOfWeek.SUN;
    }

    public DayOfWeek getNext() {
        return DayOfWeek.values()[this.number % 7];
    }

}
