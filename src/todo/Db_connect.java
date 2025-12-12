package todo;

import java.sql.Connection;
import java.sql.DriverManager;

public class Db_connect{
    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // load driver
            Connection con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/todolist", // your DB name
                "root", // XAMPP default username
                ""      // XAMPP default password (empty)
            );
            return con;
        } catch (Exception e) {
            e.printStackTrace(); // show any connection errors
            return null;
        }
    }
}
