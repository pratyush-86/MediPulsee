package com.medipulse.util;

import static org.junit.jupiter.api.Assertions.*;

import com.medipulse.exception.ValidationException;
import org.junit.jupiter.api.Test;

class ValidatorTest {
    @Test
    void validEmailIsTrimmedAndLowercased() throws Exception {
        assertEquals("olivia@email.com", Validator.email("  Olivia@Email.com "));
    }

    @Test
    void invalidEmailIsRejected() {
        assertThrows(ValidationException.class, () -> Validator.email("not-an-email"));
        assertThrows(ValidationException.class, () -> Validator.email("a@b"));
    }

    @Test
    void blankRequiredFieldIsRejected() {
        assertThrows(ValidationException.class, () -> Validator.required("   ", "Name"));
        assertThrows(ValidationException.class, () -> Validator.required(null, "Name"));
    }

    @Test
    void shortPasswordIsRejected() throws Exception {
        assertThrows(ValidationException.class, () -> Validator.password("short"));
        assertEquals("careflow123", Validator.password("careflow123"));
    }
}
