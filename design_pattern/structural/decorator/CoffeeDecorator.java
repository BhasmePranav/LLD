package structural.decorator;

public abstract class CoffeeDecorator implements Coffee{

    final Coffee coffee;

    public CoffeeDecorator(Coffee coffee)
    {
        this.coffee = coffee;
    }

}
