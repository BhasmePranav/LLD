package structural.decorator;

public class CoffeeCafe {

    public static void main(String[] args) {

        Coffee coffee = new ExtraMilkDecorator(new ExtraSugarDecorator(new SimpleCoffee()));

        System.out.println(coffee.getCoffeeDescription());

        System.out.println(coffee.getCoffeePrice());
    }
}
