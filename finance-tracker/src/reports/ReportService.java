package reports;

public class ReportService {
    
    public void printReport(Reportable reportable){
        System.out.println(reportable.generateReport());
    }

}
