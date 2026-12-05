package com.medipulse.util;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class CsvUtilTest {
    @Test
    void plainValueIsUnchanged() {
        assertEquals("Olivia", CsvUtil.escape("Olivia"));
    }

    @Test
    void nullBecomesEmpty() {
        assertEquals("", CsvUtil.escape(null));
    }

    @Test
    void commasAndQuotesAreQuoted() {
        assertEquals("\"Fever, cough\"", CsvUtil.escape("Fever, cough"));
        assertEquals("\"say \"\"hi\"\"\"", CsvUtil.escape("say \"hi\""));
    }

    @Test
    void formulaInjectionIsNeutralised() {
        assertEquals("'=SUM(A1)", CsvUtil.escape("=SUM(A1)"));
    }
}
