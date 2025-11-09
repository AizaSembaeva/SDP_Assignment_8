package visitor;

import element.*;

public class ReportVisitor implements IBankVisitor {

    @Override
    public void visit(Account account) {
        System.out.printf("Account balance: %.2f KZT\n", account.getBalance());
    }

    @Override
    public void visit(Deposit deposit) {
        System.out.printf("Deposit: %.2f KZT at %.1f\n",
                deposit.getAmount(), deposit.getRate() * 100);
    }

    @Override
    public void visit(Loan loan) {
        System.out.printf("Loan: %.2f KZT at %.1f\n",
                loan.getDebt(), loan.getInterest() * 100);
    }
}
