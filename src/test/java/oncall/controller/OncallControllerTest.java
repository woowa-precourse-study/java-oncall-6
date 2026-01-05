package oncall.controller;

import camp.nextstep.edu.missionutils.test.NsTest;
import oncall.service.OncallService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;

class OncallControllerTest extends NsTest {
    @Test
    void readDate_정상_테스트() {
        assertSimpleTest(() -> {
            runException("12,월", "준팍,도밥,고니,수아,루루,글로,솔로스타,우코,슬링키,참새,도리", "수아,루루,글로,솔로스타,우코,슬링키,참새,도리,준팍,도밥,고니");
            assertThat(output())
//                    .contains("비상 근무를 배정할 월과 시작 요일을 입력하세요>"),
                    .doesNotContain("[ERROR] 유효하지 않은 입력 값입니다. 다시 입력해 주세요.");
//                    .endsWith("평일 비상 근무 순번대로 사원 닉네임을 입력하세요>");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"17,월", "11,그", "49", " ", ""})
    void readDate_입력값_예외_테스트(String text) {
        assertSimpleTest(() -> {
            runException(text);
            assertThat(output()).contains("[ERROR] 유효하지 않은 입력 값입니다. 다시 입력해 주세요.");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"17,월", "49", " ", "",})
    void readWeekDayOrder_입력값_예외_테스트(String text) {
        assertSimpleTest(() -> {
            runException("12,월", text);
            assertThat(output()).contains("[ERROR] 유효하지 않은 입력 값입니다. 다시 입력해 주세요.");
        });
    }

    @Test
    void readWeekDayOrder_닉네임_중복_예외_테스트() {
        assertSimpleTest(() -> {
            runException("12,월", "준팍,도밥,고니,수아,루루,글로,솔로스타,우코,슬링키,참새,도리,도리");
            assertThat(output()).contains("[ERROR] 유효하지 않은 입력 값입니다. 다시 입력해 주세요.");
        });
    }

    @Test
    void readWeekDayOrder_닉네임길이초과_예외_테스트() {
        assertSimpleTest(() -> {
            runException("12,월", "준팍,도밥,고니,수아,루루루룰루룰");
            assertThat(output()).contains("[ERROR] 유효하지 않은 입력 값입니다. 다시 입력해 주세요.");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"준팍,도밥,고니", "가,나,다,라,마,바,사,아,자,차,카,타,파,하,a,b,c,d,e,f,g,h,i,j,k,l,m,n,o,p,q,r,s,t,u,v,w,s,y,z,as,ab,ac,ad"})
    void readWeekDayOrder_작업자수_예외_테스트(String text) {
        assertSimpleTest(() -> {
            runException("12,월", text);
            assertThat(output()).contains("[ERROR] 유효하지 않은 입력 값입니다. 다시 입력해 주세요.");
        });
    }

    @Test
    void readHoliDayOrder_작업자다름_예외_테스트() {
        assertSimpleTest(() -> {
            runException("12,월", "준팍,도밥,고니,수아,루루,글로", "준팍,도밥,고니,수아,루루,글로로");
            assertThat(output()).contains("[ERROR] 유효하지 않은 입력 값입니다. 다시 입력해 주세요.");
        });
    }

    @Override
    protected void runMain() {
        OncallService oncallService = new OncallService();
        OncallController oncallController = new OncallController(oncallService);
        oncallController.startOncall();
    }

}