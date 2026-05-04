import java.sql.Connection;
import java.sql.DriverManager;

public class TestConnection {
    public static void main(String[] args) throws Exception {

        String url = "jdbc:postgresql://localhost:5432/hibernate_db";
        String user = "hibernate_user";
        String password = "1234";

        Connection connection = DriverManager.getConnection(url, user, password);

        System.out.println("CONNECTED SUCCESSFULLY!");
    }
}