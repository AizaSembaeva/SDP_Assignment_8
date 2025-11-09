package element;

import visitor.IBankVisitor;

public class Deposit implements IBankProduct {
    private float amount;
    private float rate;

    public Deposit(float amount, float rate) {
        this.amount = amount;
        this.rate = rate;
    }

    public float getAmount() {
        return amount;
    }

    public float getRate() {
        return rate;
    }

    public void setAmount(float amount) {
        this.amount = amount;
    }

    public void setRate(float rate) {
        this.rate = rate;
    }

    public void addInterest(float profit) {
        amount += profit;
    }

    @Override
    public void accept(IBankVisitor visitor) {
        visitor.visit(this);
    }
}