package transactions;

import java.util.ArrayList;
import java.util.List;

public class TransactionHistory {
    private List<Transaction> transactionHistory;
    

    public TransactionHistory(){
        this.transactionHistory = new ArrayList<>();
    }

    public void addTransactionToHistory(Transaction item){
        transactionHistory.add(item);
    }

    public void addTransactionToHistory(String description, double amount){
        Transaction newTransaction = Transaction.createTransaction(description, amount);
        transactionHistory.add(newTransaction);
    }

    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder("Transaction History:\n");
        for (Transaction t : transactionHistory){
            sb.append(t.toString()).append("\n");
        }
        return sb.toString();
    }
}
