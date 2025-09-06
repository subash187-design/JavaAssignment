package Assignment;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class BillingAppMain {
    public static void main(String[] args) {
      List<String> basicFeatures = Arrays.asList("1 User", "5GB Storage", "Email Support");
        List<String> proFeatures = Arrays.asList("5 Users", "100GB Storage", "Priority Support");
        Plan basicMonthly = new MonthlyPlan(1, "Basic Monthly", 499.0, basicFeatures, 7);
        Plan proAnnual   = new AnnualPlan(2, "Pro Annual", 999.0, proFeatures, 14);
        Subscriber alice = new Subscriber(101, "Alice", "alice@example.com", basicMonthly);
        Subscriber bob   = new Subscriber(102, "Bob", "bob@example.com", proAnnual);
        BillingService billing = new BillingService();
        System.out.println("=== Initial Subscribers ===");
        System.out.println(alice);
        System.out.println(bob);
        var inv1 = billing.generateInvoice(alice);                        
        var inv2 = billing.generateInvoice(bob, true, 10.0, "WELCOME100"); 
        System.out.println("\n=== Generated Invoices ===");
        System.out.println(inv1);
        System.out.println(inv2);
        billing.recordPayment(inv1.getInvoiceNo());
        alice.changePlan(proAnnual);
        billing.refreshAging();
        billing.showRevenueReport();
        billing.listOverdue();
        try (Scanner sc = new Scanner(System.in)) {
            String choice;
            do {
                System.out.println("""
                        \nMenu:
                        1) Generate invoice for Alice (no proration)
                        2) Generate invoice for Bob (proration + 10% + WELCOME100)
                        3) Pay first pending invoice
                        4) Show revenue report
                        5) Show overdue invoices
                        0) Exit
                        Enter choice:""");
                choice = sc.nextLine().trim();
                switch (choice) {
                    case "1" -> System.out.println(billing.generateInvoice(alice));
                    case "2" -> System.out.println(billing.generateInvoice(bob, true, 10, "WELCOME100"));
                    case "3" -> {
                        var opt = billing.getInvoices().stream()
                                .filter(i -> !"Paid".equals(i.getState()))
                                .findFirst();
                        if (opt.isPresent()) {
                            billing.recordPayment(opt.get().getInvoiceNo());
                            System.out.println("Paid Invoice#" + opt.get().getInvoiceNo());
                        } else {
                            System.out.println("No pending invoices to pay.");
                        }
                    }
                    case "4" -> billing.showRevenueReport();
                    case "5" -> billing.listOverdue();
                    case "0" -> System.out.println("Goodbye!");
                    default -> System.out.println("Invalid choice.");
                }
                if (!"0".equals(choice)) billing.refreshAging();
            } while (!"0".equals(choice));
        }
    }
}
