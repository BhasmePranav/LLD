package creational.singletone;

public class DBConnection {

    private static DBConnection dbconnection;
    private static int counter = 0;

    private DBConnection()
    {
        counter++;
    };


    public static DBConnection getInstance()
    {
        if(dbconnection == null)
        {
            synchronized (DBConnection.class) {
                dbconnection = new DBConnection();
                System.out.println(counter);
                return dbconnection;
            }
        }
        else
        {
            System.out.println(counter);
            return dbconnection;
        }

    }


}
