package Assignment;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class BillingService {
    private final List<Invoice> invoices = new ArrayList<>();
    public Invoice generateInvoice(Subscriber sub) {
        return generateInvoice(sub, false, 0.0, null);
    }

    public Invoice generateInvoice(Subscriber sub, boolean proration) {
        return generateInvoice(sub, proration, 0.0, null);
    }

    public Invoice generateInvoice(Subscriber sub, boolean proration, double discountPercent) {
        return generateInvoice(sub, proration, discountPercent, null);
    }

    public Invoice generateInvoice(Subscriber sub, boolean proration, double discountPercent, String couponCode) {
        double amount = sub.getCurrentPlan().computeAmount();

        if (proration) {
            amount *= 0.5; 
        }
        if (discountPercent > 0) {
            amount = amount * (1 - discountPercent / 100.0);
        }
        if (couponCode != null && couponCode.equalsIgnoreCase("WELCOME100")) {
            amount = Math.max(0, amount - 100); 
        }

        LocalDate due = LocalDate.now().plusDays(7);
        Invoice inv = new Invoice(sub.getId(), round2(amount), due);
        invoices.add(inv);
        return inv;
    }

    public void recordPayment(int invoiceNo) {
        for (Invoice inv : invoices) {
            if (inv.getInvoiceNo() == invoiceNo && !"Paid".equals(inv.getState())) {
                inv.markPaid();
                break;
            }
        }
    }

    public void refreshAging() {
        LocalDate today = LocalDate.now();
        for (Invoice inv : invoices) {
            if (inv.isOverdue(today)) inv.markOverdue();
        }
    }

    public void showRevenueReport() {
        double paid = 0;
        double pending = 0;
        double overdue = 0;
        for (Invoice inv : invoices) {
            switch (inv.getState()) {
                case "Paid" -> paid += inv.getAmount();
                case "Pending" -> pending += inv.getAmount();
                case "Overdue" -> overdue += inv.getAmount();
                default -> {}
            }
        }
        System.out.println("=== Revenue Report ===");
        System.out.printf("Collected (Paid): ₹%.2f%n", paid);
        System.out.printf("Pending:          ₹%.2f%n", pending);
        System.out.printf("Overdue:          ₹%.2f%n", overdue);
        System.out.println("======================");
    }

    public void listOverdue() {
        System.out.println("=== Overdue Invoices ===");
        invoices.stream().filter(i -> "Overdue".equals(i.getState()))
                .forEach(i -> System.out.println(i.toString()));
        System.out.println("========================");
    }

    public List<Invoice> getInvoices() { return invoices; }

    private double round2(double v) { return Math.round(v * 100.0) / 100.0; }
}


