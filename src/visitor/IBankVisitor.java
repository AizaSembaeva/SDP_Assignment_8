package visitor;

import element.*;

public interface IBankVisitor {
    void visit(Account account);
    void visit(Deposit deposit);
    void visit(Loan loan);
}

