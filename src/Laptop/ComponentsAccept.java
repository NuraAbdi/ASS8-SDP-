package Laptop;

import visitor.Visitor;

public interface ComponentsAccept {
    void accept(Visitor visitor);
}
