package lsp;

public class BirdHandler {

    public static void main(String[] args) {

        Bird p = new Penguin();
        Flyable s = new Sparrow();
        Bird s1 = new Sparrow();

        s.fly();
        s1.walk();

        //p.fly();      this wont work as fly is not part of birf it is part of flyable
        p.walk();

    }
}
