package oncall.controller;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

class OncallControllerTest extends NsTest {
    @Test
    void readDate_정상_테스트() {
        assertSimpleTest(() -> {
            runException("12,월");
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

    @Override
    protected void runMain() {
        OncallController oncallController = new OncallController();
        oncallController.startOncall();
    }

}