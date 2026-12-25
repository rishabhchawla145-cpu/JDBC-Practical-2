import java.sql.*;

public class StatementDemo {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/jdbc_practical";
        String user = "root";
        String password = "root";

        try {
            // Connect to database
            Connection con = DriverManager.getConnection(url, user, password);

            // Create Statement
            Statement st = con.createStatement();

            // Insert student record
            String insert = "INSERT INTO students (name, course, email) " +
                    "VALUES ('Karan', 'BSc CS', 'karan@gmail.com')";

            st.executeUpdate(insert);

            System.out.println("Student Added Successfully!");

            // Display all student records
            String select = "SELECT * FROM students";

            ResultSet rs = st.executeQuery(select);

            System.out.println("\nStudent Records:");
            System.out.println("-----------------------------");

            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Name: " + rs.getString("name"));
                System.out.println("Course: " + rs.getString("course"));
                System.out.println("Email: " + rs.getString("email"));
                System.out.println("-----------------------------");
            }

            // Close connections
            rs.close();
            st.close();
            con.close();

        } catch (SQLException e) {
            System.out.println("Database Error!");
            e.printStackTrace();
        }
    }
}


