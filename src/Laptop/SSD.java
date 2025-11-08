package Laptop;

import visitor.Visitor;

public class SSD implements ComponentsAccept {
    private final int capacityGB;
    private final double price;
    private final double weight;

    public SSD(int capacityGB, double price, double weight) {
        this.capacityGB = capacityGB;
        this.price = price;
        this.weight = weight;
    }

    public int getCapacityGB() { return capacityGB; }
    public double getPrice() { return price; }
    public double getWeight() { return weight; }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
