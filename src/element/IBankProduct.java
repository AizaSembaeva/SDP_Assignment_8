package element;

import visitor.IBankVisitor;

public interface IBankProduct {
    void accept(IBankVisitor visitor);
}
