package structural.facade;

public class TheaterManger {

    public static void main(String[] args) {

        HomeTheaterFacade facade = new HomeTheaterFacade();


        facade.startMovie();

        System.out.println("\n\n");

        facade.endMovie();

    }
}
