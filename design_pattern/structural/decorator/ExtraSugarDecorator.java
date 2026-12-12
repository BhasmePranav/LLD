package structural.decorator;

public class ExtraSugarDecorator extends CoffeeDecorator {

    public ExtraSugarDecorator(Coffee coffee)
    {
        super(coffee);
    }

    public String getCoffeeDescription()
    {
        return coffee.getCoffeeDescription()+"  with Extra Sugar Added : ";
    }


    public Integer getCoffeePrice()
    {
        return coffee.getCoffeePrice() + 10;
    }

}
