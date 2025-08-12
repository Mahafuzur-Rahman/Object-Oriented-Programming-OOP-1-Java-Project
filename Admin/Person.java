import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class Person extends JFrame implements ActionListener {
    JLabel nameLabel, idLabel, creditCompletedLabel, coursesCompletedLabel;
    JTextArea coursesTextArea;

    public Person(String name, String id) {
        super("Dashboard");
        this.setSize(800, 450);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(null);

        nameLabel = new JLabel("Name: " + name);
        nameLabel.setBounds(50, 30, 200, 30);
        panel.add(nameLabel);

        idLabel = new JLabel("ID: " + id);
        idLabel.setBounds(50, 60, 200, 30);
        panel.add(idLabel);

        creditCompletedLabel = new JLabel("Credit completed: 9");
        creditCompletedLabel.setBounds(50, 100, 200, 30);
        panel.add(creditCompletedLabel);

        coursesCompletedLabel = new JLabel("Courses completed:");
        coursesCompletedLabel.setBounds(50, 130, 200, 30);
        panel.add(coursesCompletedLabel);

        coursesTextArea = new JTextArea();
        coursesTextArea.setEditable(false);
        coursesTextArea.setBounds(50, 160, 700, 180);
        panel.add(coursesTextArea);

        JButton backButton = new JButton("Back");
        backButton.setBounds(300, 360, 200, 30);
        backButton.addActionListener(this);
        panel.add(backButton);
        readNameId("username.txt");
        this.add(panel);

        setCourseDetails();
    }

    // Default Constructor
    public Person() {
        // Provide default values or handle appropriately
        this("Default Name", "Default ID");
	   
    }
     public void readNameId(String filePath) {
    try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
        String line;
        while ((line = reader.readLine()) != null) {
            if (line.startsWith("Name: ")) {
                String name = line.substring("Name: ".length());
                nameLabel.setText("Name: " + name);
            } else if (line.startsWith("ID: ")) {
                String id = line.substring("ID: ".length());
                idLabel.setText("ID: " + id);
            }
        }
    } catch (IOException e) {
        e.printStackTrace(); // Print the exception details for debugging
        System.err.println("Error reading from file: " + e.getMessage());
    }
}

    private void setCourseDetails() {
        String[] courses = {
                "1. Math 1\nSection: A\nTime: 8 AM - 10 AM",
                "2. Physics 1\nSection: D\nTime: 2 PM - 4 PM",
                "3. Chemistry 1\nSection: G\nTime: 10 AM - 12 PM"
        };

        StringBuilder coursesInfo = new StringBuilder();
        for (String course : courses) {
            coursesInfo.append(course).append("\n\n");
        }
        coursesTextArea.setText(coursesInfo.toString());
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getActionCommand().equals("Back")) {
            // Perform the action when the back button is clicked
            // For example, going back to the previous screen or frame
            // Assuming you have another frame named PreviousFrame
            // PreviousFrame previousFrame = new PreviousFrame(); // Replace with your frame name
            // previousFrame.setVisible(true);
            // this.setVisible(false);

            // For demonstration, just close the current frame
            this.setVisible(false);
        }
    }

    public static void main(String[] args) {
        // Example usage
        SwingUtilities.invokeLater(() -> {
            Person project = new Person("John Doe", "JD001");
            project.setVisible(true);
        });
    }
}
