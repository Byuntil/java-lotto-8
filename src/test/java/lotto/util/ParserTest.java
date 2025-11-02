package lotto.util;

import lotto.util.exception.UtilErrorMessage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatIllegalArgumentException;

class ParserTest {

    private static Parser parser;

    @BeforeEach
    void setUp() {
        parser = new Parser();
    }

    @Test
    @DisplayName("문자열이 숫자일때 Integer 타입으로 변환된다")
    void success_parseStringToIntegerTest() {
        // given
        String value = "1";
        // when
        // then
        assertThat(parser.parseStringToInteger(value))
                .isInstanceOfSatisfying(Integer.class, integer -> assertThat(integer).isEqualTo(1));
    }

    @ParameterizedTest
    @ValueSource(strings = {"a", ";"})
    @DisplayName("문자열이 숫자가 아닐때 예외를 던진다")
    void fail_parseStringToIntegerTest(String value) {
        assertThatIllegalArgumentException()
                .isThrownBy(() -> parser.parseStringToInteger(value))
                .withMessage(UtilErrorMessage.NOT_NUMBER.getMessage());
    }
}