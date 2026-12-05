package com.medipulse.service;

import static org.junit.jupiter.api.Assertions.*;

import com.medipulse.model.Appointment;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

class AnalyticsServiceTest {
    private final AnalyticsService service = new AnalyticsService();

    private Appointment appt(int id, String doctor, String status) {
        return new Appointment(id, "Patient", doctor, "2026-12-01", "10:00", status, "");
    }

    private final List<Appointment> data = Arrays.asList(
        appt(1, "Dr A", "PENDING"), appt(2, "Dr A", "CONFIRMED"),
        appt(3, "Dr B", "PENDING"), appt(4, "Dr A", "PENDING"));

    @Test
    void groupsByStatus() {
        Map<String, Long> m = service.statusSummary(data);
        assertEquals(3L, m.get("PENDING").longValue());
        assertEquals(1L, m.get("CONFIRMED").longValue());
    }

    @Test
    void topDoctorsAreOrderedAndLimited() {
        Map<String, Long> top = service.topDoctors(data, 1);
        assertEquals(1, top.size());
        assertEquals(3L, top.get("Dr A").longValue());
    }

    @Test
    void emptyListGivesEmptyMaps() {
        assertTrue(service.statusSummary(Arrays.asList()).isEmpty());
    }
}
