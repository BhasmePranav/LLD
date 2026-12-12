package behavioural.template;

public class Tea extends HotDrinks {

    @Override
    public void addBrew() {
        System.out.println("Added Tea ");

    }

    @Override
    public void addCondiments() {
        System.out.println("Added cardimon and Elaichi");
    }
}
