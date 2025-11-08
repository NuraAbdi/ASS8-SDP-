package visitor;

import Laptop.*;

public interface Visitor {
    void visit(Processor processor);
    void visit(RAM ram);
    void visit(SSD ssd);
    void visit(Display display);
}
