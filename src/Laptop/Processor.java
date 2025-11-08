package Laptop;

import Laptop.ComponentsAccept;
import visitor.Visitor;

public class Processor implements ComponentsAccept {
    private final String model;
    private final double price;
    private final double weight;

    public Processor(String model, double price, double weight) {
        this.model = model;
        this.price = price;
        this.weight = weight;
    }

    public String getModel() { return model; }
    public double getPrice() { return price; }
    public double getWeight() { return weight; }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
