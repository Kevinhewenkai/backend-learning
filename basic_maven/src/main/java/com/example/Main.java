package com.example;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Please provide files path");
        }
        Path filePath = Path.of(args[0]);
        Theater theater;
        try {
            theater = new Theater(Files.readString(filePath));
        } catch (IOException e) {
            throw new RuntimeException(e.getMessage());
        }
        Scanner scanner = new Scanner(System.in);

        while (true) {
            String next = scanner.nextLine();
            String[] text = next.split(" ");
            if (text[0].equalsIgnoreCase("quit")) {
                return;
            } else if (text[0].equalsIgnoreCase("book")) {
                if (text.length == 2) theater.bookSeat(text[1]);
            } else if (text[0].equalsIgnoreCase("cancel")) {
                if (text.length == 2) theater.cancelBooking(text[1]);
            } else if (text[0].equalsIgnoreCase("report")) {
                theater.report();
            }
            else {
                System.out.println("%s invalid input".formatted(text[0]));
            }
        }
    }
}