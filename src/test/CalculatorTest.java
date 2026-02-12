package test;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculatorTest {

    // A simple method to add two numbers
    public int add(int a, int b) {
        return a + b;
    }

    // A test case for the add method
    @Test
    public void testAdd() {
        // Arrange: setting up the calculator object and expected output
        CalculatorTest calculator = new CalculatorTest();
        int expected = 10;

        // Act: calling the add method with two numbers
        int actual = calculator.add(5, 5);

        // Assert: check if the result is as expected
        assertEquals(expected, actual, "The add method should return the sum of two numbers");
    }
}