package structural.composite;

public class Computer {

    public static void main(String[] args) {

        Folder folder = new Folder("Cricket");
        folder.addItem(new File("Virat", 18));
        folder.addItem(new File("Ponting", 10));
        folder.addItem(new File("kane", 11));

        Folder root = new Folder("Games");
        root.addItem(new File("Hockey", 55));
        root.addItem(new File("FootBall", 111));
        root.addItem(folder);

        root.print();
    }
}
