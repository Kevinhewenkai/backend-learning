package com.example;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Please provide files path");
            return;
        }
        Path filePath = Path.of(args[0]);
        Theater theater;
        try {
            theater = new Theater(Files.readString(filePath));
        } catch (IOException e) {
            throw new RuntimeException("Fail to read the filePath " + filePath, e);
        }
        Scanner scanner = new Scanner(System.in);

        while (scanner.hasNextLine()) {
            String next = scanner.nextLine();
            if (next.isBlank()) {
                continue;
            }
            List<String> text = Arrays.stream(next.split(" ")).filter(a -> !a.isBlank()).toList();
            if (text.getFirst().equalsIgnoreCase("quit")) {
                return;
            } else if (text.getFirst().equalsIgnoreCase("book")) {
                if (text.size() == 2) {
                  try {
                      theater.bookSeat(text.get(1));
                  }  catch (Exception e) {
                      System.out.println("Invalid Seat");
                  }
                }
                else System.out.println("please provide one seatNumber each time. example: book A1");
            } else if (text.getFirst().equalsIgnoreCase("cancel")) {
                if (text.size() == 2) {
                    try {
                        theater.cancelBooking(text.get(1));
                    } catch (Exception e) {
                        System.out.println("Invalid Seat");
                    }
                }
                else System.out.println("please provide one seatNumber each time. example: cancel A1");
            } else if (text.getFirst().equalsIgnoreCase("report")) {
                theater.report();
            } else {
                System.out.printf("%s invalid input%n", text.getFirst());
            }
        }
    }
}