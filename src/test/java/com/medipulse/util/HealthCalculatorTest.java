package com.medipulse.util;

import static org.junit.jupiter.api.Assertions.*;

import com.medipulse.exception.ValidationException;
import org.junit.jupiter.api.Test;

class HealthCalculatorTest {
    @Test
    void computesBmi() throws Exception {
        assertEquals(22.86, HealthCalculator.bmi(70, 175), 0.01);
    }

    @Test
    void categoriesAreCorrect() {
        assertEquals("Underweight", HealthCalculator.category(17.0));
        assertEquals("Normal", HealthCalculator.category(22.0));
        assertEquals("Overweight", HealthCalculator.category(27.0));
        assertEquals("Obese", HealthCalculator.category(35.0));
    }

    @Test
    void unrealisticInputIsRejected() {
        assertThrows(ValidationException.class, () -> HealthCalculator.bmi(0, 170));
        assertThrows(ValidationException.class, () -> HealthCalculator.bmi(70, 10));
    }
}
