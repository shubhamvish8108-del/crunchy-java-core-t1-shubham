package com.crunchycode;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    static ArrayList<String> names = new ArrayList<>();
    static ArrayList<Double> values = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while (running) {
            printMenu();
            int choice = readInt(sc, "Choose an option: ");
            switch (choice) {
                case 1 -> addRecord(sc);
                case 2 -> listRecords();
                case 3 -> searchRecords(sc);
                case 4 -> deleteRecordPrompt(sc);
                case 5 -> System.out.println("TODO: summary");
                case 0 -> running = false;
                default -> System.out.println("Invalid option.");
            }
        }
        System.out.println("Goodbye!");
    }

    static void printMenu() {
        System.out.println("\n1. Add  2. List  3. Search  4. Delete  5. Summary  0. Exit");
    }

    static int readInt(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }

    static String readText(Scanner sc, String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    static double readDouble(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }

    static void addRecord(Scanner sc) {
        String name = readText(sc, "Name: ");
        double value = readDouble(sc, "Value: ");
        names.add(name);
        values.add(value);
        System.out.println("Added.");
    }

    static void listRecords() {
        if (names.isEmpty()) {
            System.out.println("No records yet.");
            return;
        }
        for (int i = 0; i < names.size(); i++) {
            System.out.println((i + 1) + ". " + names.get(i) + " - " + values.get(i));
        }
    }

    static void searchRecords(Scanner sc) {
        String query = readText(sc, "Search for: ").toLowerCase();
        boolean found = false;
        for (int i = 0; i < names.size(); i++) {
            if (names.get(i).toLowerCase().contains(query)) {
                System.out.println((i + 1) + ". " + names.get(i) + " - " + values.get(i));
                found = true;
            }
        }
        if (!found) {
            System.out.println("No match found.");
        }
    }

    static boolean deleteRecord(int index) {
        if (index < 0 || index >= names.size()) {
            return false;
        }
        names.remove(index);
        values.remove(index);
        return true;
    }

    static void deleteRecordPrompt(Scanner sc) {
        listRecords();
        if (names.isEmpty()) {
            return;
        }
        int number = readInt(sc, "Record number to delete: ");
        if (deleteRecord(number - 1)) {
            System.out.println("Deleted.");
        } else {
            System.out.println("Invalid record number.");
        }
    }
}