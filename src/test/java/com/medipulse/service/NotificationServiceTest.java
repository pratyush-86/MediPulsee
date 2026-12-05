package com.medipulse.service;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/** Verifies the background worker threads write to the activity log. */
class NotificationServiceTest {
    @Test
    void messageIsLoggedByWorkerThread() throws Exception {
        NotificationService svc = NotificationService.getInstance();
        svc.notifyAsync("unit-test-event");
        boolean found = false;
        for (int i = 0; i < 40 && !found; i++) {
            Thread.sleep(50);
            found = svc.recent().stream().anyMatch(s -> s.contains("unit-test-event"));
        }
        assertTrue(found, "event should appear in the log");
    }
}
