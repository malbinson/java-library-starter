import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

class Loan {

    private Book book;
    private Member member;
    private int loanLength = 14;
    private LocalDate checkoutDate;
    private LocalDate dueDate;
    private LocalDate returnDate;

    public Loan(Book b, Member m){
        book = b;
        member = m;
        checkoutDate = LocalDate.now();
        dueDate = checkoutDate.plusDays(loanLength);
    }

    public Book getBook(){
        return book;
    }

    public Member getMember(){
        return member;
    }

    public LocalDate getDueDate(){
        return dueDate;
    }

    public LocalDate getReturnDate(){
        return returnDate;
    }

    public void returnBook(){
        book.setIsAvailable(true);
        returnDate = LocalDate.now();
    }

    public boolean isOverdue(){
        return dueDate.isBefore(LocalDate.now());
    }

    public double calculateFine(double rate){
        return Math.max(0,rate * ChronoUnit.DAYS.between(LocalDate.now(),dueDate));
    }

}