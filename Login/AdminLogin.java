 import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.Map;

public class AdminLogin extends JFrame {
    private JLabel usernameLabel, passwordLabel;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private JButton loginButton;
    private JPanel panel; // Add panel instance
     
    // Store default usernames and passwords in a Map
    private Map<String, String> defaultCredentials;

    public AdminLogin() {
        setTitle("Admin Login");
        setLayout(null);
        setLocationRelativeTo(null);

        panel = new JPanel(); // Instantiate the panel
        panel.setLayout(null); // Set layout for the panel
        panel.setBounds(0, 0, 320, 180); // Set bounds for the panel

        usernameLabel = new JLabel("Username:");
        usernameLabel.setBounds(20, 20, 80, 25);
        panel.add(usernameLabel);

        usernameField = new JTextField();
        usernameField.setBounds(110, 20, 180, 25);
        panel.add(usernameField);

        passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(20, 50, 80, 25);
        panel.add(passwordLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(110, 50, 180, 25);
        panel.add(passwordField);

        loginButton = new JButton("Signin"); // Corrected button variable
        loginButton.setBounds(110, 90, 80, 30);
        panel.add(loginButton);

        add(panel); // Add panel to the frame

        // Update the defaultCredentials map with the new usernames and passwords
        defaultCredentials = new HashMap<>();
        defaultCredentials.put("admin", "password"); // Default credentials
        defaultCredentials.put("Sakib", "1234"); // Additional default credentials
        defaultCredentials.put("Mushi", "7890"); // Additional default credentials
        defaultCredentials.put("Tamim", "5678"); // Additional default credentials

        // Adding action listener to the login button
        loginButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                // Get the entered username and password
                String enteredUsername = usernameField.getText();
                String enteredPassword = new String(passwordField.getPassword());

                // Check if the entered username exists in the default credentials
                if (defaultCredentials.containsKey(enteredUsername)) {
                    String storedPassword = defaultCredentials.get(enteredUsername);

                    // Check if the entered password matches the stored password
                    if (enteredPassword.equals(storedPassword)) {
                        // If matched, show a success message and close the login window
                        JOptionPane.showMessageDialog(null, "Login Successful! Welcome, Admin!");
                        AdminInterface a2 = new AdminInterface();
                        a2.setVisible(true);
                        dispose(); // Close the login window
                    } else {
                        // If password doesn't match, show an error message
                        JOptionPane.showMessageDialog(null, "Invalid password");
                    }
                } else {
                    // If username doesn't exist, show an error message
                    JOptionPane.showMessageDialog(null, "Username not found");
                }
            }
        });

        setSize(320, 180);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setVisible(true);
    }

    public static void main(String[] args)
	{
        // Run the Admin Login GUI
        new AdminLogin();
    }
}
