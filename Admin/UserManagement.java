import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import javax.swing.*;
import java.io.BufferedReader;
import java.io.FileReader;
import javax.swing.JOptionPane;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


public class UserManagement extends JFrame {
    private JLabel nameLabel, idLabel, roleLabel;
    private JTextField nameField, idField;
    private JComboBox<String> roleComboBox;
    private JButton viewUsersButton, editUserButton, suspendUserButton, backButton;
	

    public UserManagement() {
        setTitle("User Management");
        setLayout(null);

        nameLabel = new JLabel("Name:");
        nameLabel.setBounds(20, 20, 80, 25);
        add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(110, 20, 200, 25);
        add(nameField);

        idLabel = new JLabel("ID:");
        idLabel.setBounds(20, 50, 80, 25);
        add(idLabel);

        idField = new JTextField();
        idField.setBounds(110, 50, 200, 25);
        add(idField);

        roleLabel = new JLabel("Role:");
        roleLabel.setBounds(20, 80, 80, 25);
        add(roleLabel);

        String[] roles = {"Admin", "Instructor", "Student"};
        roleComboBox = new JComboBox<>(roles);
        roleComboBox.setBounds(110, 80, 100, 25);
        add(roleComboBox);

        viewUsersButton = new JButton("View Users");
        viewUsersButton.setBounds(70, 120, 120, 30);
        add(viewUsersButton);

        
        suspendUserButton = new JButton("Suspend User");
        suspendUserButton.setBounds(220, 120, 120, 30);
        add(suspendUserButton);

        backButton = new JButton("Back");
        backButton.setBounds(160, 160, 80, 30);
        add(backButton);
        
        viewUsersButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
				String n = nameField.getText();
				String i = idField.getText();
				searchName("username.txt",n,i);
				
                // Logic to view users
                // Add your implementation here
            }
        });

       

       
        suspendUserButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
               JOptionPane.showMessageDialog(null, "The user is suspended", "User Suspended", JOptionPane.INFORMATION_MESSAGE); 
            }
        });

        backButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                AdminInterface f1 = new AdminInterface();
				f1.setVisible(true);
				setVisible(false);
            }
        });

        setSize(430, 230);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setVisible(true);
    }
 public void searchName(String filePath, String desiredName, String desiredID) {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            StringBuilder text = new StringBuilder();
            while ((line = reader.readLine()) != null) {
                text.append(line).append("\n");
            }

            String patternString = "Name: " + desiredName + "\nID: " + desiredID;
            Pattern pattern = Pattern.compile(Pattern.quote(patternString));
            Matcher matcher = pattern.matcher(text);

            if (matcher.find()) {
				JOptionPane.showMessageDialog(null,"Student Found","Success",JOptionPane.INFORMATION_MESSAGE);
                Person p12 = new Person();
				p12.setVisible(true);
				setVisible(false);
            } else {
                JOptionPane.showMessageDialog(null,"Student not found!","Error",JOptionPane.ERROR_MESSAGE);
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
    }






    // Method to handle writing data to a text file (Sample implementation)
    private void saveUserDataToFile(String userData) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("userdata.txt", true))) {
            writer.write(userData);
            writer.newLine();
        } catch (IOException e) {
            e.printStackTrace(); // Handle the exception according to your application's needs
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new UserManagement();
        });
    }
}
