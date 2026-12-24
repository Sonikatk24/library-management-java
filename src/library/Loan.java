package library;

import java.time.LocalDate;

public class Loan {
    private final int bookId;
    private final int memberId;
    private final LocalDate issuedOn;
    private final LocalDate dueOn;
    private LocalDate returnedOn;

    public Loan(int bookId, int memberId, LocalDate issuedOn, LocalDate dueOn) {
        this.bookId = bookId;
        this.memberId = memberId;
        this.issuedOn = issuedOn;
        this.dueOn = dueOn;
    }

    public int getBookId() { return bookId; }
    public int getMemberId() { return memberId; }
    public LocalDate getIssuedOn() { return issuedOn; }
    public LocalDate getDueOn() { return dueOn; }
    public LocalDate getReturnedOn() { return returnedOn; }
    public boolean isActive() { return returnedOn == null; }
    void markReturned(LocalDate date) { this.returnedOn = date; }
}
