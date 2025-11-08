package Laptop;

import visitor.Visitor;

public class RAM implements ComponentsAccept {
    private final int sizeGB;
    private final double price;
    private final double weight;

    public RAM(int sizeGB, double price, double weight) {
        this.sizeGB = sizeGB;
        this.price = price;
        this.weight = weight;
    }

    public int getSizeGB() { return sizeGB; }
    public double getPrice() { return price; }
    public double getWeight() { return weight; }

    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }
}
