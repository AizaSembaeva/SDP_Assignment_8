package element;

import visitor.IBankVisitor;

public class Account implements IBankProduct {
    private float balance;

    public Account(float balance) {
        this.balance = balance;
    }

    public float getBalance() {
        return balance;
    }

    public void setBalance(float balance) {
        this.balance = balance;
    }

    public void deposit(float amount) {
        balance += amount;
    }

    @Override
    public void accept(IBankVisitor visitor) {
        visitor.visit(this);
    }
}
