package com.medipulse.model;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/** Tests inheritance, polymorphism and the factory. */
class UserModelTest {
    @Test
    void factoryCreatesCorrectSubclass() {
        assertTrue(UserFactory.create(1, "A", "a@x.com", "1", "ADMIN", null) instanceof Admin);
        assertTrue(UserFactory.create(2, "B", "b@x.com", "2", "DOCTOR", "ENT") instanceof Doctor);
        assertTrue(UserFactory.create(3, "C", "c@x.com", "3", "PATIENT", null) instanceof Patient);
    }

    @Test
    void dashboardPathIsPolymorphic() {
        User[] users = {
            new Admin(1, "A", "a@x.com", ""), new Doctor(2, "B", "b@x.com", "", "ENT"), new Patient(3, "C", "c@x.com", "")
        };
        String[] expected = {"/admin", "/doctor", "/patient"};
        for (int i = 0; i < users.length; i++) {
            assertEquals(expected[i], users[i].getDashboardPath());
        }
    }

    @Test
    void doctorLabelIncludesSpecialization() {
        assertEquals("Doctor (Cardiology)", new Doctor(2, "B", "b@x.com", "", "Cardiology").getRoleLabel());
        assertEquals("Doctor (General)", new Doctor(2, "B", "b@x.com", "", null).getRoleLabel());
    }

    @Test
    void initialsAndNullPhone() {
        User u = new Patient(3, "Olivia Brown", "o@x.com", null);
        assertEquals("OB", u.getInitials());
        assertEquals("", u.getPhone());
    }
}
