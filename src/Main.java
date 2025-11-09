import element.*;
import visitor.*;

public class Main {
    public static void main(String[] args) {
        IBankProduct[] products = {
                new Account(5000f),
                new Deposit(100000f, 0.13f),
                new Loan(80000f, 0.12f, 10000f)
        };

        System.out.println("\nBefore update: \n");
        ReportVisitor report = new ReportVisitor();
        for (IBankProduct p : products) {
            p.accept(report);
        }

        System.out.println("\nUpdating: \n");
        MonthlyUpdateVisitor update = new MonthlyUpdateVisitor();
        for (IBankProduct p : products) {
            p.accept(update);
        }

        System.out.println("\nAfter update: \n");
        for (IBankProduct p : products) {
            p.accept(report);
        }
    }
}