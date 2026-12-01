package calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Your tests for the Calculator class.
 * <p>
 * Write at least one test for every rule in the specification (the JavaDoc in Calculator.java).
 * Above every test, write a short comment explaining WHY you test this case.
 */
class CalculatorTest {

    private static final double DELTA = 1e-9;

    private Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    // Example "happy path" test: adding two positive numbers.
    @Test
    void addReturnsSumOfTwoPositiveNumbers() {
        assertEquals(5.0, calculator.add(2.0, 3.0), DELTA);
    }

    void testAdd(double a, double b, double expected) {
        assertEquals(expected, calculator.add(a, b), DELTA);
        assertEquals(expected, calculator.add(b, a), DELTA); // test commutativity
    }

    // Common test cases for addition
    @ParameterizedTest
    @CsvSource({
        "0, 0, 0",
        "1, 0, 1", // test identity element
        "1, 2, 3",
        "-1, 2, 1",
        "1, -2, -1",
        "-1, -2, -3", // test negative numbers
    })
    void addInts(double a, double b, double expected) {
        testAdd(a, b, expected);
    }

    // Common test cases for double addition
    @ParameterizedTest
    @CsvSource({
        "2.5, 0.0, 2.5", // test identity element
        "1.23, 4.56, 5.79",
        "-1.23, 4.56, 3.33",
        "1.23, -4.56, -3.33",
        "-1.23, -4.56, -5.79", // test negative numbers
        "0.1, 0.2, 0.3", // test le funny
    })
    void addDoubles(double a, double b, double expected) {
        testAdd(a, b, expected);
    }

    void testSubtract(double a, double b, double expected) {
        assertEquals(expected, calculator.subtract(a, b), DELTA);
        assertEquals(-expected, calculator.subtract(b, a), DELTA); // test anti-commutativity
    }

    // Common test cases for subtraction
    @ParameterizedTest
    @CsvSource({
        "0, 0, 0",
        "1, 0, 1", // test identity element
        "1, 2, -1",
        "-1, 2, -3",
        "1, -2, 3",
        "-1, -2, 1", // test negative numbers
    })
    void subtractInts(double a, double b, double expected) {
        testSubtract(a, b, expected);
    }

    // Common test cases for double subtraction
    @ParameterizedTest
    @CsvSource({
        "2.5, 0.0, 2.5", // test identity element
        "1.23, 4.56, -3.33",
        "-1.23, 4.56, -5.79",
        "1.23, -4.56, 5.79",
        "-1.23, -4.56, 3.33", // test negative numbers
        "0.3, 0.2, 0.1", // test le funny
    })
    void subtractDoubles(double a, double b, double expected) {
        testSubtract(a, b, expected);
    }

    void testMultiply(double a, double b, double expected) {
        assertEquals(expected, calculator.multiply(a, b), DELTA);
        assertEquals(expected, calculator.multiply(b, a), DELTA); // test commutativity
    }

    // Common test cases for multiplication
    @ParameterizedTest
    @CsvSource({
        "1, 1, 1",
        "2, 1, 2", // test identity element
        "-1, 2, -2",
        "-1, -1, 1", // test negation
        "1, 2, 2",
        "-1, 2, -2",
        "1, -2, -2",
        "-1, -2, 2", // test negative numbers
    })
    void multiplyInts(double a, double b, double expected) {
        testMultiply(a, b, expected);
    }

    // Common test cases for double multiplication
    @ParameterizedTest
    @CsvSource({
        "2.5, 1, 2.5", // test identity element
        "2, 0.5, 1",
        "2.5, 0.4, 1.0", // test multiplicative inverse
        "-1, 2.5, -2.5", // test negation
        "1.23, 4.56, 5.6088",
        "-1.23, 4.56, -5.6088",
        "1.23, -4.56, -5.6088",
        "-1.23, -4.56, 5.6088", // test negative numbers
    })
    void multiplyDoubles(double a, double b, double expected) {
        testMultiply(a, b, expected);
    }

    void testDivide(double a, double b, double expected) {
        if (b == 0) {
            assertThrows(ArithmeticException.class, () -> calculator.divide(a, b)); // test division by zero
            return;
        }
        assertEquals(expected, calculator.divide(a, b), DELTA);
        if (a != 0) {
            assertEquals(1 / expected, calculator.divide(b, a), DELTA); // test reciprocal if possible
        }
    }

    // Common test cases for division
    @ParameterizedTest
    @CsvSource({
        "1, 1, 1",
        "2, 1, 2",
        "2.5, 1, 2.5", // test identity element
        "1, 2, 0.5",
        "-1, 2, -0.5",
        "1, -2, -0.5",
        "-1, -2, 0.5", // test negative numbers
        "1.5, 2.5, 0.6",
        "-1.5, 2.5, -0.6",
        "1.5, -2.5, -0.6",
        "-1.5, -2.5, 0.6", // test doubles
    })
    void divide(double a, double b, double expected) {
        testDivide(a, b, expected);
    }

    // Division by zero is undefined
    @Test
    void divideByZero() {
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(1, 0));
        assertThrows(IllegalArgumentException.class, () -> calculator.divide(0, 0));
    }

    void testPower(double base, int exponent, double expected) {
        assertEquals(expected, calculator.power(base, exponent), DELTA);
    }

    // Common test cases for exponentiation
    @ParameterizedTest
    @CsvSource({
        "1, 1, 1",
        "0, 1, 0",
        "2.5, 1, 2.5", // test identity element
        "1, 0, 1", // test zero exponent
        "2, 11, 2048", // test positive exponent
        "2, -2, 0.25",
        "-2, -2, 0.25",
        "2, -3, 0.125",
        "-2, -3, -0.125", // test negative exponent

    })
    void power(double base, int exponent, double expected) {
        testPower(base, exponent, expected);
    }

    // 0^0 = 1 by convention
    @Test
    void zeroToPowerZero() {
        assertEquals(1, calculator.power(0, 0), DELTA);
    }

    void testSqrt(double x, double expected) {
        assertEquals(expected, calculator.sqrt(x), DELTA);
    }

    // Common test cases for sqrt
    @ParameterizedTest
    @CsvSource({
        "0, 0",
        "1, 1",
        "4, 2",
        "9, 3",
        "16, 4",
        "25, 5", // test perfect squares
        "2, 1.41421356237",
        "3, 1.73205080757",
        "5, 2.2360679775",
        "3.14159265359, 1.77245385091", // test non-perfect squares
    })
    void sqrt(double x, double expected) {
        testSqrt(x, expected);
    }

    // sqrt of a negative number is undefined in the real numbers
    @Test
    void sqrtNegative() {
        assertThrows(IllegalArgumentException.class, () -> calculator.sqrt(-1));
    }

    void testFactorial(int n, long expected) {
        assertEquals(expected, calculator.factorial(n), DELTA);
    }

    // Common test cases for factorial
    @ParameterizedTest
    @CsvSource({
        "0, 1",
        "1, 1",
        "2, 2",
        "3, 6",
        "4, 24",
        "5, 120",
        "6, 720",
        "7, 5040",
        "8, 40320",
        "9, 362880",
        "10, 3628800",
        "20, 2432902008176640000",
    })
    void factorial(int n, long expected) {
        testFactorial(n, expected);
    }

    // Factorial is undefined for negative n
    @Test
    void factorialNegative() {
        assertThrows(IllegalArgumentException.class, () -> calculator.factorial(-1));
    }

    // Factorial overflows long for n > 20
    @Test
    void factorialOverflow() {
        assertThrows(ArithmeticException.class, () -> calculator.factorial(21));
    }
}
