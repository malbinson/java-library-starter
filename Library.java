import java.util.*;

class Library {

    private Map<String, Book> books = new HashMap<>();
    private Map<String, Member> members = new HashMap<>();
    private List<Loan> loans = new ArrayList<>();
    private double overdueRate = .5;

    public Library(){

    }

    public void addBook(Book b){
        if(b.getIsbn()!=null && !books.containsKey(b.getIsbn())){
            books.put(b.getIsbn(), b);
        }
    }

    public void registerMember(Member m){
        if(m.getMemberId()!=null && !members.containsKey(m.getMemberId())){
            members.put(m.getMemberId(),m);
        }
    }

    public boolean checkOutBook(String memberId, String isbn){
        //(1) member exists, (2) book exists, (3) book.isAvailable() is true, and (4) member.canBorrow() is true.
        Book b = books.get(isbn);
        Member m = members.get(memberId);

        if(b!=null && m!=null && m.canBorrow() && b.isAvailable()){
            b.isAvailable = false;
            Loan loan = new Loan(b,m);
            loans.add(loan);
            m.addLoan(loan);
            return true;
        }

        return false;
    }

    public boolean returnBook(String isbn){
        //Book b = books.get(isbn);
        for(Loan loan : loans){
            if(loan.getBook().getIsbn().equals(isbn)){
                loan.returnBook();
                loan.getMember().removeLoan(loan);
                if(loan.isOverdue()){
                    loan.calculateFine(overdueRate);
                }
                return true;
            }
        }
        return false;
    }

    public List<Loan> getOverdueLoans(){
        ArrayList<Loan> overdueLoans = new ArrayList<>();
        for(Loan l : loans){
            if(l.isOverdue()){
                overdueLoans.add(l);
            }
        }
        return overdueLoans;
    } 

    public List<Book> searchBooks(String query){
        ArrayList<Book> results = new ArrayList<>();
        for (Book b : books.values()) {
            if(b.getTitle().contains(query) || b.getAuthor().contains(query)){
                results.add(b);
            }
        }
        return results;
    }

}