package visitor;

import Laptop.*;

public class PriceVisitor implements Visitor {
    private double PriceTotal = 0;

    @Override
    public void visit(Processor processor) {
        PriceTotal += processor.getPrice();
    }

    @Override
    public void visit(RAM ram) {
        PriceTotal += ram.getPrice();
    }

    @Override
    public void visit(SSD ssd) {
        PriceTotal += ssd.getPrice();
    }

    @Override
    public void visit(Display display) {
        PriceTotal += display.getPrice();
    }

    public double getPriceTotal() {
        return PriceTotal;
    }
}
