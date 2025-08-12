import javax.swing.*;

public class SystemManagement extends JFrame {
    private JLabel systemSettingsLabel, accessRightsLabel;
    private JButton configureSettingsButton, manageAccessButton, viewLogsButton, backButton;

    public SystemManagement() {
        setTitle("System Management");
        setLayout(null);

        systemSettingsLabel = new JLabel("System Settings:");
        systemSettingsLabel.setBounds(20, 20, 120, 25);
        add(systemSettingsLabel);

        configureSettingsButton = new JButton("Configure");
        configureSettingsButton.setBounds(150, 20, 120, 30);
        add(configureSettingsButton);

        accessRightsLabel = new JLabel("Access Rights:");
        accessRightsLabel.setBounds(20, 70, 120, 25);
        add(accessRightsLabel);

        manageAccessButton = new JButton("Manage Access");
        manageAccessButton.setBounds(150, 70, 150, 30);
        add(manageAccessButton);

        viewLogsButton = new JButton("View System Logs");
        viewLogsButton.setBounds(10, 120, 200, 30);
        add(viewLogsButton);

        backButton = new JButton("Back");
        backButton.setBounds(220, 120, 80, 30);
        add(backButton);
        
        // Add action listener for the Back button
        backButton.addActionListener(e -> {
            // Instantiate and display the AdminInterface when Back is clicked
            AdminInterface k1 = new AdminInterface();
            k1.setVisible(true);
            setVisible(false);
        });

        setSize(320, 200);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new SystemManagement());
    }
}
