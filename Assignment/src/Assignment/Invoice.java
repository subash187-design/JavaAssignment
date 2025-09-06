package Assignment;
import java.time.LocalDate;

public class Invoice {
    private static int seed = 1000;

    private int invoiceNo;
    private int subscriberId;
    private double amount;
    private LocalDate dueDate;
    private String state;

    public Invoice(int subscriberId, double amount, LocalDate dueDate) {
        this.invoiceNo = seed++;
        this.subscriberId = subscriberId;
        this.amount = amount;
        this.dueDate = dueDate;
        this.state = "Pending";
    }

    public int getInvoiceNo() { return invoiceNo; }
    public int getSubscriberId() { return subscriberId; }
    public double getAmount() { return amount; }
    public LocalDate getDueDate() { return dueDate; }
    public String getState() { return state; }
    public void markPaid() { this.state = "Paid"; }
    public void markOverdue() { this.state = "Overdue"; }
    public void voidInvoice() { this.state = "Void"; }
    public boolean isOverdue(LocalDate today) { return "Pending".equals(state) && dueDate.isBefore(today); }

    public String toString() {
        return "Invoice#" + invoiceNo + " sub=" + subscriberId + " amount=₹" + String.format("%.2f", amount)
                + " due=" + dueDate + " state=" + state;
    }
}

