package com.example;

import java.util.*;

// rows seats, booking
// theater -> rows -> seats -> booking
public class Theater {
    HashMap<String, Boolean> booking;
    Set<String> seats;
    HashMap<Character, List<String>> rows;

    public Theater(String input) {
        this.booking = new HashMap<>();
        this.seats = new HashSet<>();
        this.rows = new HashMap<>();
        if (input.isEmpty()) {
            throw new RuntimeException("Invalid file format");
        }

        for (String sub : input.split(",")) {
            String formatted = sub.trim().toUpperCase();
            if (formatted.isEmpty() || formatted.length() > 2
                    || formatted.charAt(0) - 'A' < 0 ||  formatted.charAt(0) - 'A' > 26
                    || formatted.charAt(1) - '0' < 0 ||  formatted.charAt(1) - '0' > 9
                    || seats.contains(formatted)
            ) {
                throw new RuntimeException("Invalid seat %s%n".formatted(sub));
            }

            seats.add(formatted);
            char row = formatted.charAt(0);
            List<String> list = rows.getOrDefault(row, new ArrayList<>());
            list.add(formatted);
            rows.put(row, rows.getOrDefault(row, list));
        }
    }

    public void bookSeat(String seatName) {
        if (!seats.contains(seatName)) {
            System.out.printf("%s is not valid%n", seatName);
            return;
        }

        if (booking.containsKey(seatName)) {
            System.out.printf("%s has been booked%n", seatName);
            return;
        }

        booking.put(seatName, true);
        System.out.printf("%s booked%n", seatName);
    }

    public void cancelBooking(String seatName) {
        if (!seats.contains(seatName)) {
            System.out.printf("%s is not valid%n", seatName);
        }

        if (booking.containsKey(seatName)) {
            booking.remove(seatName);
            System.out.printf("%s Cancelled%n", seatName);
            return;
        }

        System.out.printf("%s is already free%n", seatName);
    }


    public void report() {
        int totalCount = 0;
        for (Map.Entry<Character, List<String>> entry: this.rows.entrySet()) {
            int count = 0;
            List<String> seatsInRow = entry.getValue();
            for (String seat: seatsInRow) {
                if (booking.containsKey(seat)) {
                    count++;
                }
            }
            totalCount += count;

            System.out.printf("Row %c: %d out of %d sold%n", entry.getKey(), count, seatsInRow.size());
        }
        System.out.printf("Total: %d of %d sold %d%%%n", totalCount, seats.size(), totalCount * 100 / seats.size());
    }
}
