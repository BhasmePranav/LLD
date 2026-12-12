package behavioural.template;

public class Coffee extends HotDrinks{

    @Override
    public void addBrew() {
        System.out.println("Added Coffee");
    }

    @Override
    public void addCondiments() {
        System.out.println("Added Elaichi");
    }
}
