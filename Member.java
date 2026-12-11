import java.util.*;

class Member {

    private String memberId;
    private String name;
    private List<Loan> activeLoans = new ArrayList<>(); 


    public Member(){

    }

    public String getMemberId(){
        return memberId;
    }

    public String getName(){
        return name;
    }

    public List<Loan> getActiveLoans(){
        return activeLoans;
    }

    public void addLoan(Loan l){
        activeLoans.add(l);
    }

    public void removeLoan(Loan l){
        activeLoans.remove(l);
    }

    public boolean canBorrow(){
        return MAX_BORROW_LIMIT < activeLoans.size();
    }

}