package com.example.vms.Utils;

public class Validator {

    public static boolean isNonEmpty(String s) {
        return s != null && !s.trim().isEmpty();
    }

    public static Integer parseYear(String s) {
        try {
            int y = Integer.parseInt(s.trim());
            if (y < 1886 || y > 3000) { // 1886 first gasoline car historically
                return null;
            }
            return y;
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public static Integer parseInt(String s) {
        try {
            return Integer.parseInt(s.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public static Double parseDouble(String s) {
        try {
            return Double.parseDouble(s.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }
}
