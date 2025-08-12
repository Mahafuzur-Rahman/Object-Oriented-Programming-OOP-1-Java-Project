import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;
import java.util.Arrays;

public class LoginGUI extends JFrame implements ActionListener {
    JLabel nameLabel, idLabel, passwordLabel;
    JTextField nameField, idField;
    JPasswordField passwordField;
    JButton adminLoginButton, loginButton, registerButton;

    public LoginGUI() {
        super("Login Page");
        this.setSize(600, 600);
        setLocationRelativeTo(null);
        JPanel panel = new JPanel();
        panel.setLayout(null);

        nameLabel = new JLabel("Name:");
        nameLabel.setBounds(50, 50, 100, 30);
        panel.add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(150, 50, 200, 30);
        panel.add(nameField);

        idLabel = new JLabel("ID:");
        idLabel.setBounds(50, 100, 100, 30);
        panel.add(idLabel);

        idField = new JTextField();
        idField.setBounds(150, 100, 200, 30);
        panel.add(idField);

        passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(50, 150, 100, 30);
        panel.add(passwordLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(150, 150, 200, 30);
        panel.add(passwordField);

        adminLoginButton = new JButton("Admin Login");
        adminLoginButton.setBounds(160, 240, 120, 30);
        adminLoginButton.addActionListener(this); // Adding ActionListener to the button
        panel.add(adminLoginButton);

        loginButton = new JButton("Login");
        loginButton.setBounds(100, 200, 100, 30);
        loginButton.addActionListener(this);
        panel.add(loginButton);

        registerButton = new JButton("Register");
        registerButton.setBounds(220, 200, 100, 30);
        registerButton.addActionListener(this);
        panel.add(registerButton);

        this.add(panel);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == adminLoginButton) {
            AdminLogin adminLogin = new AdminLogin();
            adminLogin.setVisible(true);
            this.setVisible(false);
        } else if (ae.getSource() == registerButton) {
            RegistrationGUI r1 = new RegistrationGUI();
            r1.setVisible(true);
            this.setVisible(false);
        } else if (ae.getSource() == loginButton) {
            String name = nameField.getText().trim();
            String id = idField.getText().trim();
            String password = new String(passwordField.getPassword()).trim();

            try {
                BufferedReader reader = new BufferedReader(new FileReader("user_info.txt"));
                String line;
                boolean loginSuccessful = false;

                while ((line = reader.readLine()) != null) {
                    String[] userInfo = line.trim().split(",");
                    System.out.println("Read from file: " + Arrays.toString(userInfo)); // Debugging line

                    if (userInfo.length == 4) {
                        String fileName = userInfo[0].trim();
                        String fileId = userInfo[2].trim();
                        String filePassword = userInfo[3].trim();

                        if (fileName.equals(name) && fileId.equals(id) && filePassword.equals(password)) {
                            loginSuccessful = true;
                            break;
                        }
                    }
                }
                reader.close();

                if (loginSuccessful) {
                    JOptionPane.showMessageDialog(null, "Login Successful");
                    // Proceed to open the next page or perform actions
                    // Project p1 = new Project(nameField.getText(), idField.getText());
                    // p1.setVisible(true);
                    // this.setVisible(false);
                    Project p1 = new Project(nameField.getText(), idField.getText());
                    p1.setVisible(true);
                    this.setVisible(false);

                } else {
                    JOptionPane.showMessageDialog(null, "Invalid Name, ID, or Password");
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            LoginGUI loginGUI = new LoginGUI();
            loginGUI.setVisible(true);
            loginGUI.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        });
    }
}
