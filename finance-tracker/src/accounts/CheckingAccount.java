package accounts;

public class CheckingAccount extends Account {
    
    public CheckingAccount(){
        super();
    }

    private static final double MONTHLY_FEE = 2.0;

    public void processMonthlyUpdate(){
        withdraw("Checking account fee", MONTHLY_FEE);
    }
}
