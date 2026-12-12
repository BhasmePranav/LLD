package structural.decorator;

public class ExtraMilkDecorator extends CoffeeDecorator{

    public ExtraMilkDecorator(Coffee coffee)
    {
        super(coffee);
    }


    @Override
    public String getCoffeeDescription() {
        return coffee.getCoffeeDescription()+" with extra milk added : ";
    }

    @Override
    public Integer getCoffeePrice() {
        return coffee.getCoffeePrice() + 25;
    }
}
