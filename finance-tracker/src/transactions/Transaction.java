package transactions;
import java.time.LocalDate;

public class Transaction {
    private LocalDate date;
    private String description;
    private double amount;

    public Transaction (LocalDate transactionDate, String transactionDescription, double transactionAmount){
        this.date = transactionDate;
        this.description = transactionDescription;
        this.amount = transactionAmount;
    }

    public static Transaction createTransaction(String description, double amount){
        return new Transaction(LocalDate.now(), description, amount);
    }

    public LocalDate getDate(){
        return date;
    }

    public String getDescription(){
        return description;
    }

    public double getAmount(){
        return amount;
    }

    @Override
    public String toString(){
        return String.format("%s | %-20s | $%.2f", date, description, amount);
    }
}
