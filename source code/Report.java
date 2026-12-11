import java.time.LocalDate;

public class Report {
    private int report_id;
    private LocalDate generatedate;
    private String reportType;

    public Report(int report_id, LocalDate generatedate, String reportType) {
        this.report_id = report_id;
        this.generatedate = generatedate;
        this.reportType = reportType;
    }

    public int getReport_id() { return report_id; }
    public LocalDate getGeneratedate() { return generatedate; }
    public String getReportType() { return reportType; }
    public void setReportType(String reportType) { this.reportType = reportType; }

    public void generateDailyReport() { }
    public void generateMonthlyReport() { }
    public void exportReport() { }
}
