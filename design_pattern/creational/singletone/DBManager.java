package creational.singletone;

public class DBManager {

    public static void main(String[] args) {

        DBConnection db = DBConnection.getInstance();
        DBConnection db1 = DBConnection.getInstance();
        DBConnection db2 = DBConnection.getInstance();
        DBConnection db3 = DBConnection.getInstance();

    }
}
