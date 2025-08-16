package accounts;

public class SavingsAccount extends Account {

    public SavingsAccount(){
        super();
    }
    
    private static final double INTEREST_RATE = .035;
    public void processMonthlyUpdate(){
        double interestAmount = balance * INTEREST_RATE;
        deposit("Savings account interest", interestAmount);
    }
}
