package homework.lesson26;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import static org.assertj.core.api.Assertions.assertThat;

public class MathFunctionTest {

    @ParameterizedTest
    @CsvSource(textBlock = """
            0.03, 0.1
            0.3, 1
            3, 10
            24.6, 100
            100, 100
            104, 1000
            """
    )
    void shouldConvertToHigherOrder(double passedNumber, double expected){
assertThat(MathFunction.convertToHigherOrder(passedNumber)).isEqualTo(expected);
    }
}
