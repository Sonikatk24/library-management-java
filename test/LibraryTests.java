import java.time.LocalDate;
import library.Library;

/** Dependency-free tests: run with `java -cp out:test-out LibraryTests`. */
public class LibraryTests {
    static int failed = 0;

    static void check(String name, boolean ok) {
        System.out.println((ok ? "PASS  " : "FAIL  ") + name);
        if (!ok) failed++;
    }

    static boolean throwsState(Runnable r) {
        try { r.run(); return false; } catch (IllegalStateException e) { return true; }
    }

    public static void main(String[] args) {
        LocalDate d = LocalDate.of(2026, 11, 2);

        Library lib = new Library();
        lib.addBook("Clean Code", "Robert C. Martin");
        lib.addMember("Asha");
        lib.issueBook(1, 1, d);
        check("issued book becomes unavailable", !lib.getBook(1).isAvailable());
        check("cannot issue the same book twice", throwsState(() -> lib.issueBook(1, 1, d)));
        check("on-time return has no fine", lib.returnBook(1, d.plusDays(14)) == 0);

        lib.issueBook(1, 1, d);
        check("5 days late costs Rs. 10", lib.returnBook(1, d.plusDays(19)) == 10);
        check("returning a book that is not issued fails", throwsState(() -> lib.returnBook(1, d)));

        Library lib2 = new Library();
        for (int i = 1; i <= 4; i++) lib2.addBook("Book " + i, "Author");
        lib2.addMember("Ravi");
        for (int i = 1; i <= 3; i++) lib2.issueBook(i, 1, d);
        check("max 3 active loans per member", throwsState(() -> lib2.issueBook(4, 1, d)));
        check("search is case-insensitive", lib2.search("BOOK 2").size() == 1);

        if (failed > 0) { System.out.println(failed + " test(s) failed"); System.exit(1); }
        System.out.println("All tests passed");
    }
}
