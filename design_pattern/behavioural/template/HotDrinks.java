package behavioural.template;

public abstract class HotDrinks
{
    public void addMilk()
    {
        System.out.println("Added Milk");
    }

    public void addSugar()
    {
        System.out.println("Added Sugar");
    }

    public final void prepareDrink()
    {
        addMilk();
        addSugar();
        addBrew();
        addCondiments();
    }


    abstract public void addBrew();

    abstract public void addCondiments();


}
