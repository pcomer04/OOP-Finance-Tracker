import accounts.CheckingAccount;
import accounts.CreditAccount;
import accounts.SavingsAccount;
import reports.ReportService;

public class App {
    public static void main(String[] args) throws Exception {
        CheckingAccount acc = new CheckingAccount();
        acc.deposit("Paycheck", 200);
        acc.withdraw("Groceries", 50);
        acc.processMonthlyUpdate();

        CreditAccount acc2 = new CreditAccount();
        acc2.deposit("Paycheck", 25);
        acc2.withdraw("Streaming Service", 30);
        acc2.processMonthlyUpdate();

        SavingsAccount acc3 = new SavingsAccount();
        acc3.deposit("Paycheck", 500);
        acc3.processMonthlyUpdate();

        ReportService reportService = new ReportService();
        reportService.printReport(acc);
        reportService.printReport(acc2);
        reportService.printReport(acc3);
    }
}
