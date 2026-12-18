package com.example;

import java.util.*;
import java.util.stream.Collectors;

public class Theater {
    private final Map<Seat, Boolean> booking;
    private final Set<Seat> seats;

    public Theater(String input) {
        this.booking = new HashMap<>();
        this.seats = new HashSet<>();
        if (input.isBlank()) {
            throw new RuntimeException("Invalid file format");
        }

        // we not accept new line. e.g. A1,A2\nA3,B3
        for (String sub : input.split(",")) {
            Seat seat = Seat.parse(sub);
            if (seats.contains(seat)) {
                throw new RuntimeException("Invalid file format, duplicate seat");
            }
            seats.add(seat);
        }
    }

    public void bookSeat(String seatName) {
        Seat seat = Seat.parse(seatName);

        if (!seats.contains(seat)) {
            System.out.printf("%s is not valid%n", seat);
            return;
        }

        if (booking.containsKey(seat)) {
            System.out.printf("%s has been booked%n", seat);
            return;
        }

        booking.put(seat, true);
        System.out.printf("%s booked%n", seat);
    }

    public void cancelBooking(String seatName) {
        Seat seat = Seat.parse(seatName);

        if (!seats.contains(seat)) {
            System.out.printf("%s is not valid%n",  seat);
            return;
        }

        if (booking.containsKey(seat)) {
            booking.remove(seat);
            System.out.printf("%s Cancelled%n",  seat);
            return;
        }

        System.out.printf("%s is already free%n",  seat);
    }


    public void report() {
        StringBuilder report = new StringBuilder();
        // TreeMap keeps rows sorted A to Z; a plain groupingBy would use a HashMap with no order guarantee
        Map<Character, List<Seat>> map = seats.stream()
                .collect(Collectors.groupingBy(Seat::row, TreeMap::new, Collectors.toList()));



        int totalCount = 0;
        for (Map.Entry<Character, List<Seat>> entry : map.entrySet()) {
            int rowCount = 0;
            for (Seat seat: entry.getValue()) {
                if (booking.containsKey(seat)) {
                    rowCount++;
                }
            }
            report.append("Row %c: %d out of %d sold%n".formatted(entry.getKey(), rowCount, entry.getValue().size()));
            totalCount += rowCount;
        }
        report.append("Total: %d of %d sold %d%%".formatted(totalCount, seats.size(), totalCount * 100 / seats.size()));

        System.out.println(report);
    }
}
