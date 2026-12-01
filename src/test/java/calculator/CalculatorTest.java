package calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculatorTest {
    private static final double DELTA = 1e-9;
    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @ParameterizedTest
    @CsvSource({"2, 3, 5", "-4, -7, -11", "-3, 8, 5", "0, -6, -6", "0.1, 0.2, 0.3"})
    void addsSignedNumbersAndFractions(double a, double b, double expected) {
        assertEquals(expected, calculator.add(a, b), DELTA);
    }

    @ParameterizedTest
    @CsvSource({"3, 8, -5", "8, 3, 5", "-4, -7, 3", "0, 5, -5", "3.25, 0.5, 2.75"})
    void subtractsSecondArgumentFromFirst(double a, double b, double expected) {
        assertEquals(expected, calculator.subtract(a, b), DELTA);
    }

    @ParameterizedTest
    @CsvSource({"3, 4, 12", "-3, 5, -15", "3, -5, -15", "-2, -6, 12", "8, 0, 0", "0.5, 0.25, 0.125"})
    void multipliesSignedNumbersZeroAndFractions(double a, double b, double expected) {
        assertEquals(expected, calculator.multiply(a, b), DELTA);
    }

    @ParameterizedTest
    @CsvSource({"8, 2, 4", "5, 2, 2.5", "-6, 4, -1.5", "-9, -3, 3", "3, 0.5, 6", "0, 7, 0"})
    void dividesByNonzeroNumbersWithoutRounding(double a, double b, double expected) {
        assertEquals(expected, calculator.divide(a, b), DELTA);
    }

    @ParameterizedTest
    @CsvSource({"4, 0", "0, 0", "-1, -0.0"})
    void rejectsZeroDivisor(double a, double b) {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(a, b));
    }

    @ParameterizedTest
    @CsvSource({"3, 3, 27", "1.5, 2, 2.25", "-3, 3, -27", "-3, 2, 9", "0, 4, 0", "-5, 0, 1"})
    void raisesBaseToNonnegativeExponent(double base, int exponent, double expected) {
        assertEquals(expected, calculator.power(base, exponent), DELTA);
    }

    @ParameterizedTest
    @CsvSource({"4, -2, 0.0625", "-2, -3, -0.125"})
    void negativeExponentGivesReciprocal(double base, int exponent, double expected) {
        assertEquals(expected, calculator.power(base, exponent), DELTA);
    }

    @Test
    void rejectsZeroRaisedToNegativeExponent() {
        assertThrows(IllegalArgumentException.class, () -> calculator.power(0, -2));
    }

    @ParameterizedTest
    @CsvSource({"25, 5", "0, 0", "0.36, 0.6", "3, 1.7320508075688772"})
    void findsNonnegativeSquareRoot(double x, double expected) {
        assertEquals(expected, calculator.sqrt(x), DELTA);
    }

    @Test
    void rejectsSquareRootOfNegativeNumber() {
        assertThrows(IllegalArgumentException.class, () -> calculator.sqrt(-0.25));
    }

    @ParameterizedTest
    @CsvSource({"0, 1", "1, 1", "6, 720", "13, 6227020800", "20, 2432902008176640000"})
    void factorialFitsInLongThroughTwenty(int n, long expected) {
        assertEquals(expected, calculator.factorial(n));
    }

    @Test
    void rejectsNegativeFactorial() {
        assertThrows(IllegalArgumentException.class, () -> calculator.factorial(-2));
    }

    @Test
    void factorialOfTwentyOneOverflowsLong() {
        assertThrows(ArithmeticException.class, () -> calculator.factorial(21));
    }
}
