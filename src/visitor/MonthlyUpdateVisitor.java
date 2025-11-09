package visitor;

import element.*;

public class MonthlyUpdateVisitor implements IBankVisitor {
    @Override
    public void visit(Account account) {
        float monthlyFee = 100.0f;
        account.deposit(-monthlyFee);
        System.out.printf("Account updated: Monthly fee of %.2f applied. New balance: %.2f\n",
                monthlyFee, account.getBalance());
    }

    @Override
    public void visit(Deposit deposit) {
        float monthlyProfit = deposit.getAmount() * deposit.getRate() / 12f;
        deposit.addInterest(monthlyProfit);
        System.out.printf("Deposit updated: Monthly interest of %.2f added. New amount: %.2f\n",
                monthlyProfit, deposit.getAmount());
    }

    @Override
    public void visit(Loan loan) {
        float monthlyInterest = loan.getDebt() * loan.getInterest() / 12f;
        float principalPayment = loan.getMonthlyPayment() + monthlyInterest;
        loan.pay(principalPayment);

        System.out.printf("Loan updated: Interest=%.2f, Payment=%.2f, Remaining debt=%.2f\n",
                monthlyInterest, loan.getMonthlyPayment(), loan.getDebt());
    }
}
