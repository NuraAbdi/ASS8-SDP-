package Laptop;

import visitor.Visitor;

public class Display implements ComponentsAccept {
    private double sizeInches;
    private double price;
    private double weight;

    public Display(double sizeInches, double price, double weight) {
        this.sizeInches = sizeInches;
        this.price = price;
        this.weight = weight;
    }

    public double getSizeInches() { return sizeInches; }
    public double getPrice() { return price; }
    public double getWeight() { return weight; }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
