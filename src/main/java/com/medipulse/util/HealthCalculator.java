package com.medipulse.util;

import com.medipulse.exception.ValidationException;

/** Extra feature: BMI calculator shown on the patient dashboard. */
public final class HealthCalculator {
    private HealthCalculator() { }

    /** BMI = weight(kg) / height(m)^2. Height is given in centimetres. */
    public static double bmi(double weightKg, double heightCm) throws ValidationException {
        if (weightKg < 1 || weightKg > 500 || heightCm < 30 || heightCm > 275) {
            throw new ValidationException("Enter a realistic weight (kg) and height (cm)");
        }
        double m = heightCm / 100.0;
        return weightKg / (m * m);
    }

    public static String category(double bmi) {
        if (bmi < 18.5) {
            return "Underweight";
        } else if (bmi < 25) {
            return "Normal";
        } else if (bmi < 30) {
            return "Overweight";
        }
        return "Obese";
    }
}
