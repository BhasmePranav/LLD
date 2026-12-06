package lsp;

public class Sparrow extends Bird implements Flyable{

    public void walk()
    {
        System.out.println("Sparrow is Walking");
    }

    @Override
    public void fly()
    {
        System.out.println("Sparrow is Flying");
    }

}
