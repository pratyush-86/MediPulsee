package com.medipulse.util;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class PasswordUtilTest {
    @Test
    void matchesKnownSha256Vector() {
        assertEquals("ba7816bf8f01cfea414140de5dae2223b00361a396177a9cb410ff61f20015ad",
                PasswordUtil.hash("abc"));
    }

    @Test
    void hashIsDeterministicAndHex64() {
        String a = PasswordUtil.hash("careflow123");
        assertEquals(a, PasswordUtil.hash("careflow123"));
        assertEquals(64, a.length());
        assertNotEquals(a, PasswordUtil.hash("careflow124"));
    }
}
