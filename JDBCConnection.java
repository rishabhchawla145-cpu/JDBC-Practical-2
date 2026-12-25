import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class JDBCConnection {

     public static void main(String[] args) {

         String url = "jdbc:mysql://localhost:3306/jdbc_practical";
         String username = "root";
         String password = "root";

         try {
             Connection con = DriverManager.getConnection(url, username, password);
             System.out.println("Database connected Successfully!");

             con.close();

         } catch (SQLException e) {
             System.out.println("Connection failed!");
             e.printStackTrace();
         }
     }
}

