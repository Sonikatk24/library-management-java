package library;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Library lib = seed();
        if (args.length > 0 && args[0].equals("--demo")) {
            demo(lib);
        } else {
            menu(lib);
        }
    }

    private static Library seed() {
        Library lib = new Library();
        lib.addBook("Clean Code", "Robert C. Martin");
        lib.addBook("Introduction to Algorithms", "Thomas H. Cormen");
        lib.addBook("Effective Java", "Joshua Bloch");
        lib.addBook("Database System Concepts", "Abraham Silberschatz");
        lib.addBook("Head First Java", "Kathy Sierra");
        lib.addMember("Asha");
        lib.addMember("Ravi");
        return lib;
    }

    /** Scripted scenario with fixed dates so the output is reproducible. */
    private static void demo(Library lib) {
        LocalDate day1 = LocalDate.of(2026, 11, 2);
        System.out.println("== Catalogue ==");
        lib.allBooks().forEach(System.out::println);

        System.out.println("\n== Issue books on " + day1 + " ==");
        lib.issueBook(1, 1, day1);
        lib.issueBook(3, 1, day1);
        lib.issueBook(2, 2, day1);
        System.out.println("Asha has " + lib.activeLoansOf(1).size() + " active loans; due date "
                + lib.activeLoansOf(1).get(0).getDueOn());

        System.out.println("\n== Rules being enforced ==");
        try { lib.issueBook(1, 2, day1); } catch (IllegalStateException e) { System.out.println("Issue book #1 to Ravi -> " + e.getMessage()); }
        lib.issueBook(4, 1, day1);
        try { lib.issueBook(5, 1, day1); } catch (IllegalStateException e) { System.out.println("4th book for Asha -> " + e.getMessage()); }

        System.out.println("\n== Returns ==");
        System.out.println("Book #1 returned on time (day 10): fine Rs. " + lib.returnBook(1, day1.plusDays(10)));
        System.out.println("Book #2 returned 6 days late (day 20): fine Rs. " + lib.returnBook(2, day1.plusDays(20)));

        System.out.println("\n== Search \"java\" ==");
        lib.search("java").forEach(System.out::println);
    }

    private static void menu(Library lib) {
        Scanner in = new Scanner(System.in);
        while (true) {
            System.out.println("\n1) List books  2) Search  3) Add book  4) Add member  5) Issue  6) Return  0) Exit");
            System.out.print("Choice: ");
            if (!in.hasNextLine()) return;
            String choice = in.nextLine().trim();
            try {
                switch (choice) {
                    case "1" -> lib.allBooks().forEach(System.out::println);
                    case "2" -> { System.out.print("Search: "); lib.search(in.nextLine()).forEach(System.out::println); }
                    case "3" -> { System.out.print("Title: "); String t = in.nextLine(); System.out.print("Author: "); System.out.println("Added " + lib.addBook(t, in.nextLine())); }
                    case "4" -> { System.out.print("Name: "); System.out.println("Added " + lib.addMember(in.nextLine())); }
                    case "5" -> { System.out.print("Book id: "); int b = Integer.parseInt(in.nextLine().trim()); System.out.print("Member id: "); int m = Integer.parseInt(in.nextLine().trim()); System.out.println("Issued, due " + lib.issueBook(b, m, LocalDate.now()).getDueOn()); }
                    case "6" -> { System.out.print("Book id: "); int fine = lib.returnBook(Integer.parseInt(in.nextLine().trim()), LocalDate.now()); System.out.println(fine == 0 ? "Returned. No fine." : "Returned. Fine: Rs. " + fine); }
                    case "0" -> { return; }
                    default -> System.out.println("Invalid choice");
                }
            } catch (RuntimeException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
