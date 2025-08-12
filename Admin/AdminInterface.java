import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

class AdminInterface extends JFrame implements ActionListener {
    private JButton courseManagementButton, userManagementButton, systemManagementButton;

    public AdminInterface() {
        setTitle("Admin Interface");
        setLayout(null);

        courseManagementButton = new JButton("Course Management");
        courseManagementButton.setBounds(50, 50, 200, 30);
        courseManagementButton.addActionListener(this);
        add(courseManagementButton);

        userManagementButton = new JButton("User Management");
        userManagementButton.setBounds(50, 100, 200, 30);
        userManagementButton.addActionListener(this);
        add(userManagementButton);

        systemManagementButton = new JButton("System Management");
        systemManagementButton.setBounds(50, 150, 200, 30);
        systemManagementButton.addActionListener(this);
        add(systemManagementButton);

        setSize(300, 250); // Adjusted height after removing a button
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setVisible(true);
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == courseManagementButton) {
            CourseManagement c3 = new CourseManagement();
            c3.setVisible(true);
            this.setVisible(false);
        } else if (ae.getSource() == userManagementButton) {
            UserManagement u1 = new UserManagement();
            u1.setVisible(true);
            this.setVisible(false);
        } else if (ae.getSource() == systemManagementButton) {
            SystemManagement s3 = new SystemManagement();
            s3.setVisible(true);
            this.setVisible(false);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new AdminInterface());
    }
}
