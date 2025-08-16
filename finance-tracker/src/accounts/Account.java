package accounts;

import reports.Reportable;
import transactions.TransactionHistory;
import utils.AccountUtils;

public abstract class Account implements Reportable {

    private int accountNumber;
    protected double balance;
    protected TransactionHistory transactions;

    public Account() {
        this.accountNumber = AccountUtils.generateAccountNumber();
        this.balance = 0;
        this.transactions = new TransactionHistory();
    }

    public void deposit(String description, double depositAmount){
        balance = balance + depositAmount;
        this.transactions.addTransactionToHistory(description, depositAmount);
    }

    public void withdraw(String description, double withdrawAmount){
        balance = balance - withdrawAmount;
        this.transactions.addTransactionToHistory(description, withdrawAmount);
    }

    public int getAccountNumber(){
        return accountNumber;
    }

    public double getBalance(){
        return balance;
    }

     public TransactionHistory getHistory() {
        return transactions;
    }

    @Override
    public String generateReport(){
        StringBuilder sb = new StringBuilder();
        sb.append("Account Report - ").append(accountNumber).append("\n");
        sb.append("Balance: $").append(String.format("%.2f", balance)).append("\n");
        sb.append(transactions.toString());
        return sb.toString();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Account other = (Account) obj;
        return this.accountNumber == other.accountNumber;
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(accountNumber);
        }

    public abstract void processMonthlyUpdate();
}
