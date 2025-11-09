package element;

import visitor.IBankVisitor;

public class Loan implements IBankProduct {
    private float debt;
    private float interest;
    private float monthlyPayment;

    public Loan(float debt, float interest, float monthlyPayment) {
        this.debt = debt;
        this.interest = interest;
        this.monthlyPayment = monthlyPayment;
    }

    public float getDebt() {
        return debt;
    }

    public float getInterest() {
        return interest;
    }

    public float getMonthlyPayment() {
        return monthlyPayment;
    }

    public void setDebt(float debt) {
        this.debt = debt;
    }

    public void setInterest(float interest) {
        this.interest = interest;
    }

    public void setMonthlyPayment(float monthlyPayment) {
        this.monthlyPayment = monthlyPayment;
    }

    public void pay(float amount) {
        debt -= amount;
    }

    @Override
    public void accept(IBankVisitor visitor) {
        visitor.visit(this);
    }
}
