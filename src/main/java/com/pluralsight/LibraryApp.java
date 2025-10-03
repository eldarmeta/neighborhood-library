package com.pluralsight;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class LibraryApp {
    private static final Scanner sc = new Scanner(System.in);
    private static final Book[] inventory = new Book[20];

    public static void main(String[] args) {
        seed();
        run();
        System.out.println("Goodbye!");
    }

    private static void header(String title) {
        System.out.println();
        System.out.println("=== Neighborhood Library ===");
        System.out.println("-- " + title + " --");
    }

    private static void run() {
        boolean running = true;
        while (running) {
            header("HOME");
            System.out.println("1) Show available books");
            System.out.println("2) Show checked out books");
            System.out.println("3) Exit");
            System.out.print("Select an option: ");
            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1" -> showAvailable();
                case "2" -> showCheckedOut();
                case "3" -> running = false;
                default -> {
                    System.out.println("Error: try again :)");
                    pause();
                }
            }
        }
    }

    private static void showAvailable() {
        header("Available");
        List<Book> list = getAllAvailable();
        if (list.isEmpty()) {
            System.out.println("No available books.");
            pause();
            return;
        }
        for (Book b : list) {
            System.out.println(b.getId() + ") " + b.getTitle());
        }
        System.out.println("------------------");
        System.out.print("Enter book ID to check out or 3 to go back: ");
        String input = sc.nextLine().trim();
        if (input.equals("3")) {
            return;
        }
        Integer id = parseId(input, 1, inventory.length);
        if (id == null) {
            System.out.println("Error: please enter a whole number ID (1-20)");
            pause();
            return;
        }
        Book book = findById(id);
        if (book == null) {
            System.out.println("Error: ID must be between 1 and " + inventory.length);
            pause();
            return;
        }
        if (book.isCheckedOut()) {
            System.out.println("Error: this book is checked out.");
            pause();
            return;
        }
        System.out.print("Enter your name: ");
        String name = sc.nextLine().trim();
        if (!isNonEmpty(name)) {
            System.out.println("Error: name cannot be empty.");
            pause();
            return;
        }
        try {
            book.checkOut(name);
            System.out.println(book.getTitle() + " checked out to " + book.getCheckOutTo());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        pause();
    }

    private static void showCheckedOut() {
        header("Checked Out");
        List<Book> list = getAllCheckedOut();
        if (list.isEmpty()) {
            System.out.println("No books are currently checked out.");
            pause();
            return;
        }
        for (Book b : list) {
            System.out.println(b.getId() + ") " + b.getTitle() + " — " + b.getCheckOutTo());
        }
        System.out.println("----------------------");
        System.out.println("0) Check in a book     3) Back");
        System.out.print("Select an option: ");
        String choice = sc.nextLine().trim();
        if (choice.equals("3")) {
            return;
        }
        if (!choice.equals("0")) {
            System.out.println("Error: type 0 to check in a book or 3 to go back.");
            pause();
            return;
        }
        System.out.print("Enter Book ID to check in: ");
        String idStr = sc.nextLine().trim();
        Integer id = parseId(idStr, 1, inventory.length);
        if (id == null) {
            System.out.println("Error: please enter a whole number ID (1-20)");
            pause();
            return;
        }
        Book book = findById(id);
        if (book == null) {
            System.out.println("Error: invalid Book ID.");
            pause();
            return;
        }
        if (!book.isCheckedOut()) {
            System.out.println("Error: this book is not checked out.");
            pause();
            return;
        }
        try {
            book.checkIn();
            System.out.println(book.getTitle() + " has been checked in.");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        pause();
    }

    private static void seed() {
        inventory[0] = new Book(1, "0001", "Clean Code");
        inventory[1] = new Book(2, "0002", "Java OOP");
        inventory[2] = new Book(3, "0003", "Discrete Math");
        inventory[3] = new Book(4, "0004", "Algorithms");
        inventory[4] = new Book(5, "0005", "Data Structures");
        inventory[5] = new Book(6, "0006", "CS50");
        inventory[6] = new Book(7, "0007", "Python");
        inventory[7] = new Book(8, "0008", "Spring Boot");
        inventory[8] = new Book(9, "0009", "Docker");
        inventory[9] = new Book(10, "0010", "AWS");
        inventory[10] = new Book(11, "0011", "Jenkins");
        inventory[11] = new Book(12, "0012", "Kubernetes");
        inventory[12] = new Book(13, "0013", "JavaScript");
        inventory[13] = new Book(14, "0014", "Deep Learning");
        inventory[14] = new Book(15, "0015", "C++");
        inventory[15] = new Book(16, "0016", "Agile");
        inventory[16] = new Book(17, "0017", "SRE");
        inventory[17] = new Book(18, "0018", "Clean Architecture");
        inventory[18] = new Book(19, "0019", "Design Patterns");
        inventory[19] = new Book(20, "0020", "Divine Comedy");
    }

    private static Book findById(int id) {
        if (id < 1 || id > inventory.length) return null;
        return inventory[id - 1];
    }

    private static List<Book> getAllAvailable() {
        List<Book> list = new ArrayList<>();
        for (Book b : inventory) {
            if (!b.isCheckedOut()) {
                list.add(b);
            }
        }
        return list;
    }

    private static List<Book> getAllCheckedOut() {
        List<Book> list = new ArrayList<>();
        for (Book b : inventory) {
            if (b.isCheckedOut()) {
                list.add(b);
            }
        }
        return list;
    }

    private static void pause() {
        System.out.print("Press enter to continue...");
        sc.nextLine();
    }

    private static Integer parseId(String s, int min, int max) {
        try {
            int id = Integer.parseInt(s);
            if (id < min || id > max) return null;
            return id;
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private static boolean isNonEmpty(String s) {
        return s != null && !s.trim().isEmpty();
    }
}
