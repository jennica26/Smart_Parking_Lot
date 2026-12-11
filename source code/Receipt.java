import java.time.LocalDate;

public class Receipt {
    private int receiptid;
    private LocalDate dateIssued;
    private String status;

    public Receipt(int receiptid, LocalDate dateIssued, String status) {
        this.receiptid = receiptid;
        this.dateIssued = dateIssued;
        this.status = status;
    }

    public int getReceiptid() { return receiptid; }
    public LocalDate getDateIssued() { return dateIssued; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public void generateReceipt() { status = "Generated"; }
    public void printReceipt() { }
    public void sendReceipt() { }
}
