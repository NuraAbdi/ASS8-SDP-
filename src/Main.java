import Laptop.*;
import visitor.*;

public class Main {
    public static void main(String[] args) {
        ComponentsAccept[] components = {
                new Processor("Intel i7", 300, 0.2),
                new RAM(16, 100, 0.1),
                new SSD(512, 150, 0.15),
                new Display(15.6, 200, 0.8)
        };

        PriceVisitor priceVisitor = new PriceVisitor();
        WeightVisitor weightVisitor = new WeightVisitor();

        for (ComponentsAccept component : components) {
            component.accept(priceVisitor);
            component.accept(weightVisitor);
        }

        System.out.println("Price(TOTAL): $" + priceVisitor.getPriceTotal());
        System.out.println("Weight(TOTAL): " + weightVisitor.getWeightTotal() + " kg");
    }
}
