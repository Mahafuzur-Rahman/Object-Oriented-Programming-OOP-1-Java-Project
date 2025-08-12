import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class RegistrationGUI extends JFrame implements ActionListener {
    JLabel nameLabel, emailLabel, idLabel, passwordLabel;
    JTextField nameField, emailField, idField;
    JPasswordField passwordField;
    JButton registerButton, backButton;

    public RegistrationGUI() {
        super("Registration Page");
        this.setSize(600, 600);
        this.setLocationRelativeTo(null);
        JPanel panel = new JPanel();
        panel.setLayout(null);

        nameLabel = new JLabel("Name:");
        nameLabel.setBounds(50, 50, 100, 30);
        panel.add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(150, 50, 200, 30);
        panel.add(nameField);

        emailLabel = new JLabel("Email:");
        emailLabel.setBounds(50, 100, 100, 30);
        panel.add(emailLabel);

        emailField = new JTextField();
        emailField.setBounds(150, 100, 200, 30);
        panel.add(emailField);

        idLabel = new JLabel("ID:");
        idLabel.setBounds(50, 150, 100, 30);
        panel.add(idLabel);

        idField = new JTextField();
        idField.setBounds(150, 150, 200, 30);
        panel.add(idField);

        passwordLabel = new JLabel("Password:");
        passwordLabel.setBounds(50, 200, 100, 30);
        panel.add(passwordLabel);

        passwordField = new JPasswordField();
        passwordField.setBounds(150, 200, 200, 30);
        panel.add(passwordField);

        registerButton = new JButton("Register");
        registerButton.setBounds(170, 250, 100, 30);
        registerButton.addActionListener(this);
        panel.add(registerButton);

        backButton = new JButton("Back");
        backButton.setBounds(50, 250, 100, 30);
        backButton.addActionListener(this);
        panel.add(backButton);

        this.add(panel);
    }
	public void nameId(String n, String i, String fileName) {
    try (FileWriter writer = new FileWriter(fileName,true)) {
        writer.write("Name: " + n + "\n");
        writer.write("ID: " + i + "\n");
    } catch (IOException e) {
        System.err.println("Error writing to file: " + e.getMessage());
    }
}


    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == backButton) {
            LoginGUI a1 = new LoginGUI();
            a1.setVisible(true);
            this.setVisible(false);
        } else if (ae.getSource() == registerButton) {
            String name = nameField.getText().trim();
            String email = emailField.getText().trim();
            String id = idField.getText().trim();
			nameId(name,id,"username.txt");
            String password = new String(passwordField.getPassword()).trim();

            if (!name.isEmpty() && !email.isEmpty() && !id.isEmpty() && !password.isEmpty()) {
                try {
                    FileWriter writer = new FileWriter("user_info.txt", true);
                    writer.write(name + "," + email + "," + id + "," + password + "\n");
                    writer.close();

                    JOptionPane.showMessageDialog(null, "Registration Successful");

                    LoginGUI a1 = new LoginGUI();
                    a1.setVisible(true);
                    this.setVisible(false);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } else {
                JOptionPane.showMessageDialog(null, "Please fill in all fields");
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            RegistrationGUI registrationGUI = new RegistrationGUI();
            registrationGUI.setVisible(true);
            registrationGUI.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        });
    }
}
