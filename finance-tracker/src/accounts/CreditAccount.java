package accounts;

public class CreditAccount extends Account{

    public CreditAccount(){
        super();
    }


    private static final double INTEREST_RATE = 0.12; // 12% annual interest rate
    private static final double CASHBACK = 1.5;
    public void processMonthlyUpdate(){
        double currentBalance = getBalance(); // Use getter if balance is private
        if(currentBalance < 0){
          double interestFee = Math.abs(currentBalance) * INTEREST_RATE;
          withdraw("Negative credit balance fee", interestFee);
        } else{
            deposit("Credit card cash back", CASHBACK);
        }
    }
    
}
