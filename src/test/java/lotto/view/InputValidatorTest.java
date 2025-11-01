package lotto.view;

import lotto.view.exception.InputErrorMessages;
import lotto.view.exception.InputException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class InputValidatorTest {

    @Test
    @DisplayName("양의 정수를 입력하면 예외가 발생하지 않는다")
    void success_inputPositiveIntegerTest() {
        // given
        String number = "1";
        // when
        // then
        assertThatCode(() -> InputValidator.validateBlankValue(number))
                .doesNotThrowAnyException();
    }

    @Test
    @DisplayName("입력이 null일때 예외가 발생한다")
    void fail_inputNullTest() {
        // given
        String number = null;
        // when
        // then
        assertThatThrownBy(() -> InputValidator.validateBlankValue(number))
                .isInstanceOf(InputException.class)
                .hasMessage(InputErrorMessages.BLANK_VALUE.getValue())
        ;
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    @DisplayName("빈 문자열을 입력하면 예외가 발생한다")
    void fail_inputBlankValueTest(String blankValue) {
        assertThatThrownBy(() -> InputValidator.validateBlankValue(blankValue))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(InputErrorMessages.BLANK_VALUE.getValue());
    }

}