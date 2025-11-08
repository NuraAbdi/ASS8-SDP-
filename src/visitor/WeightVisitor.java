package visitor;

import Laptop.*;

public class WeightVisitor implements Visitor {
    private double WeightTotal = 0;

    @Override
    public void visit(Processor processor) {
        WeightTotal += processor.getWeight();
    }

    @Override
    public void visit(RAM ram) {
        WeightTotal += ram.getWeight();
    }

    @Override
    public void visit(SSD ssd) {
        WeightTotal += ssd.getWeight();
    }

    @Override
    public void visit(Display display) {
        WeightTotal += display.getWeight();
    }

    public double getWeightTotal() {
        return WeightTotal;
    }
}
