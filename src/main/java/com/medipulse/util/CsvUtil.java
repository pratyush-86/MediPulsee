package com.medipulse.util;

/** Small helper for safe CSV export. */
public final class CsvUtil {
    private CsvUtil() { }

    /**
     * Escapes one CSV field: quotes values containing commas/quotes/newlines and
     * neutralises spreadsheet formula injection (cells starting with = + @).
     */
    public static String escape(String value) {
        if (value == null) {
            return "";
        }
        String v = value;
        if (!v.isEmpty() && "=+@".indexOf(v.charAt(0)) >= 0) {
            v = "'" + v;
        }
        if (v.contains(",") || v.contains("\"") || v.contains("\n")) {
            v = "\"" + v.replace("\"", "\"\"") + "\"";
        }
        return v;
    }
}
