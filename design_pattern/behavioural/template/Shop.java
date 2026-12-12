package behavioural.template;

public class Shop {

    public static void main(String[] args) {

        HotDrinks coffee = new Coffee();
        HotDrinks tea = new Tea();

        coffee.prepareDrink();

        System.out.println("\n");

        tea.prepareDrink();

    }
}
