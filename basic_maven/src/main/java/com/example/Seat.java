package com.example;

import java.util.Comparator;

public record Seat(char row, int number) {
    public Seat {
        if (number <= 0) throw new IllegalArgumentException("invalid seat number");
        if (!Character.isUpperCase(row) || !Character.isLetter(row)) throw new IllegalArgumentException("invalid seat row");
    }

    public static Seat parse(String str) {
        String s = str.trim();
        if (s.length() < 2) throw new IllegalArgumentException("invalid seat input");
        return new Seat(s.toUpperCase().charAt(0), Integer.parseInt(s.substring(1)));
    }

    @Override
    public String toString() {
        if (Character.isLetter(row) && Character.isUpperCase(row) && number > 0)
            return String.valueOf(row) + number;

        return "";
    }
}