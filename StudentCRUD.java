
import java.sql.*;
import java.util.Scanner;

public class StudentCRUD {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/jdbc_practical";
        String username = "root";
        String password = "root";

        Scanner sc = new Scanner(System.in);

        try {
            Connection con = DriverManager.getConnection(
                    url, username, password
            );

            System.out.println("Database Connected!");

            int choice;

            do {
                System.out.println("\n--- STUDENT MANAGEMENT ---");
                System.out.println("1. Insert Student");
                System.out.println("2. Display Students");
                System.out.println("3. Update Student");
                System.out.println("4. Delete Student");
                System.out.println("5. Exit");

                System.out.print("Enter your choice: ");
                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        sc.nextLine();

                        System.out.print("Enter name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter course: ");
                        String course = sc.nextLine();

                        System.out.print("Enter email: ");
                        String email = sc.nextLine();

                        String insert = "INSERT INTO students (name, course, email) VALUES (?, ?, ?)";

                        PreparedStatement ps = con.prepareStatement(insert);
                        ps.setString(1, name);
                        ps.setString(2, course);
                        ps.setString(3, email);

                        ps.executeUpdate();

                        System.out.println("Student Added!");
                        ps.close();
                        break;

                    case 2:
                        Statement st = con.createStatement();

                        ResultSet rs = st.executeQuery(
                                "SELECT * FROM students"
                        );

                        while (rs.next()) {
                            System.out.println(
                                    rs.getInt("id") + " " +
                                            rs.getString("name") + " " +
                                            rs.getString("course") + " " +
                                            rs.getString("email")
                            );
                        }

                        rs.close();
                        st.close();
                        break;

                    case 3:
                        System.out.print("Enter student ID: ");
                        int updateId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter new name: ");
                        String newName = sc.nextLine();

                        String update = "UPDATE students SET name=? WHERE id=?";

                        PreparedStatement ps2 = con.prepareStatement(update);
                        ps2.setString(1, newName);
                        ps2.setInt(2, updateId);

                        int updated = ps2.executeUpdate();

                        System.out.println(updated > 0 ?
                                "Student Updated!" : "Student Not Found!");

                        ps2.close();
                        break;

                    case 4:
                        System.out.print("Enter student ID: ");
                        int deleteId = sc.nextInt();

                        String delete = "DELETE FROM students WHERE id=?";

                        PreparedStatement ps3 = con.prepareStatement(delete);
                        ps3.setInt(1, deleteId);

                        int deleted = ps3.executeUpdate();

                        System.out.println(deleted > 0 ?
                                "Student Deleted!" : "Student Not Found!");

                        ps3.close();
                        break;

                    case 5:
                        System.out.println("Exiting...");
                        break;

                    default:
                        System.out.println("Invalid Choice!");
                }

            } while (choice != 5);

            con.close();
            sc.close();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
