package com.medipulse.service;

import static org.junit.jupiter.api.Assertions.*;

import com.medipulse.exception.ValidationException;
import org.junit.jupiter.api.Test;

class AppointmentServiceTest {
    @Test
    void futureSlotIsAccepted() {
        assertDoesNotThrowSlot("2099-01-01", "10:30");
    }

    @Test
    void pastSlotIsRejected() {
        assertThrows(ValidationException.class, () -> AppointmentService.validateSlot("2000-01-01", "10:30"));
    }

    @Test
    void badFormatAndBlankAreRejected() {
        assertThrows(ValidationException.class, () -> AppointmentService.validateSlot("abc", "10:30"));
        assertThrows(ValidationException.class, () -> AppointmentService.validateSlot("2099-01-01", ""));
    }

    private void assertDoesNotThrowSlot(String d, String t) {
        try {
            AppointmentService.validateSlot(d, t);
        } catch (ValidationException e) {
            fail("Slot should be valid: " + e.getMessage());
        }
    }
}
