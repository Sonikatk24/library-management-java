package library;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Core business logic: books, members, issuing, returning and fines. */
public class Library {
    public static final int LOAN_DAYS = 14;
    public static final int FINE_PER_DAY = 2;   // rupees per late day
    public static final int MAX_ACTIVE_LOANS = 3;

    private final Map<Integer, Book> books = new LinkedHashMap<>();
    private final Map<Integer, Member> members = new LinkedHashMap<>();
    private final List<Loan> loans = new ArrayList<>();
    private int nextBookId = 1;
    private int nextMemberId = 1;

    public Book addBook(String title, String author) {
        if (title == null || title.isBlank()) throw new IllegalArgumentException("Title is required");
        Book b = new Book(nextBookId++, title.trim(), author == null ? "Unknown" : author.trim());
        books.put(b.getId(), b);
        return b;
    }

    public Member addMember(String name) {
        if (name == null || name.isBlank()) throw new IllegalArgumentException("Name is required");
        Member m = new Member(nextMemberId++, name.trim());
        members.put(m.getId(), m);
        return m;
    }

    public Loan issueBook(int bookId, int memberId, LocalDate on) {
        Book book = books.get(bookId);
        if (book == null) throw new IllegalArgumentException("No such book: " + bookId);
        if (!members.containsKey(memberId)) throw new IllegalArgumentException("No such member: " + memberId);
        if (!book.isAvailable()) throw new IllegalStateException("Book is already issued");
        if (activeLoansOf(memberId).size() >= MAX_ACTIVE_LOANS)
            throw new IllegalStateException("Member already has " + MAX_ACTIVE_LOANS + " books");
        Loan loan = new Loan(bookId, memberId, on, on.plusDays(LOAN_DAYS));
        loans.add(loan);
        book.setAvailable(false);
        return loan;
    }

    /** Returns the fine (in rupees) for this return; 0 if on time. */
    public int returnBook(int bookId, LocalDate on) {
        for (Loan loan : loans) {
            if (loan.getBookId() == bookId && loan.isActive()) {
                loan.markReturned(on);
                books.get(bookId).setAvailable(true);
                long lateDays = ChronoUnit.DAYS.between(loan.getDueOn(), on);
                return lateDays > 0 ? (int) lateDays * FINE_PER_DAY : 0;
            }
        }
        throw new IllegalStateException("This book is not currently issued");
    }

    public List<Book> search(String query) {
        String q = query.toLowerCase();
        List<Book> found = new ArrayList<>();
        for (Book b : books.values())
            if (b.getTitle().toLowerCase().contains(q) || b.getAuthor().toLowerCase().contains(q)) found.add(b);
        return found;
    }

    public List<Loan> activeLoansOf(int memberId) {
        List<Loan> active = new ArrayList<>();
        for (Loan l : loans) if (l.getMemberId() == memberId && l.isActive()) active.add(l);
        return active;
    }

    public List<Book> allBooks() { return new ArrayList<>(books.values()); }
    public Member getMember(int id) { return members.get(id); }
    public Book getBook(int id) { return books.get(id); }
}
