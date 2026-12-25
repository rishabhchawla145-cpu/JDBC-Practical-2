
import javax.swing.*;
import java.awt.*;
import java.sql.*;

public class BloodBankLogin extends JFrame {

    JTextField username;
    JPasswordField password;

    public BloodBankLogin() {

        setTitle("Blood Bank Login");
        setSize(450, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(null);
        panel.setBackground(Color.WHITE);

        JLabel title = new JLabel("Blood Bank Login");
        title.setFont(new Font("Arial", Font.BOLD, 24));
        title.setBounds(105, 40, 250, 40);
        panel.add(title);

        JLabel userLabel = new JLabel("Username:");
        userLabel.setBounds(70, 130, 100, 30);
        panel.add(userLabel);

        username = new JTextField();
        username.setBounds(170, 130, 180, 30);
        panel.add(username);

        JLabel passLabel = new JLabel("Password:");
        passLabel.setBounds(70, 190, 100, 30);
        panel.add(passLabel);

        password = new JPasswordField();
        password.setBounds(170, 190, 180, 30);
        panel.add(password);

        JButton login = new JButton("Login");
        login.setBounds(100, 270, 100, 35);
        panel.add(login);

        JButton clear = new JButton("Clear");
        clear.setBounds(230, 270, 100, 35);
        panel.add(clear);

        login.addActionListener(e -> checkLogin());

        clear.addActionListener(e -> {
            username.setText("");
            password.setText("");
        });

        add(panel);
        setVisible(true);
    }

    private void checkLogin() {

        String user = username.getText();
        String pass = new String(password.getPassword());

        String url = "jdbc:mysql://localhost:3306/jdbc_practical";
        String dbUser = "root";
        String dbPassword = "root";

        String query = "SELECT * FROM users WHERE username = ? AND password = ?";

        try (
                Connection con = DriverManager.getConnection(
                        url, dbUser, dbPassword
                );
                PreparedStatement ps = con.prepareStatement(query)
        ) {

            ps.setString(1, user);
            ps.setString(2, pass);

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    JOptionPane.showMessageDialog(
                            this, "Login Successful!"
                    );
                } else {
                    JOptionPane.showMessageDialog(
                            this, "Invalid Username or Password!"
                    );
                }
            }

        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(
                    this, "Database Connection Error: " + ex.getMessage()
            );
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new BloodBankLogin());
    }
}
