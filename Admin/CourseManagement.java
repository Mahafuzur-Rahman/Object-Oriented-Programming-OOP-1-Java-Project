import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileWriter;
import java.io.IOException;
import javax.swing.*;

public class CourseManagement extends JFrame {
    private JLabel nameLabel, codeLabel, instructorLabel, descriptionLabel, timeLabel, sectionLabel;
    private JTextField nameField, codeField, instructorField, timeField;
    private JTextArea descriptionArea;
    private JComboBox<String> sectionComboBox;
    private JButton addButton, editButton, removeButton, backButton;

    public CourseManagement() {
        setTitle("Course Management");
        setLayout(null);

        nameLabel = new JLabel("Course Name:");
        nameLabel.setBounds(20, 20, 100, 25);
        add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(130, 20, 200, 25);
        add(nameField);

        codeLabel = new JLabel("Course Code:");
        codeLabel.setBounds(20, 50, 100, 25);
        add(codeLabel);

        codeField = new JTextField();
        codeField.setBounds(130, 50, 200, 25);
        add(codeField);

        instructorLabel = new JLabel("Instructor:");
        instructorLabel.setBounds(20, 80, 100, 25);
        add(instructorLabel);

        instructorField = new JTextField();
        instructorField.setBounds(130, 80, 200, 25);
        add(instructorField);

        timeLabel = new JLabel("Course Time:");
        timeLabel.setBounds(20, 110, 100, 25);
        add(timeLabel);

        timeField = new JTextField();
        timeField.setBounds(130, 110, 200, 25);
        add(timeField);

        sectionLabel = new JLabel("Section:");
        sectionLabel.setBounds(20, 140, 100, 25);
        add(sectionLabel);

        String[] sections = {"A", "B", "C", "D"};
        sectionComboBox = new JComboBox<>(sections);
        sectionComboBox.setBounds(130, 140, 70, 25);
        add(sectionComboBox);

        descriptionLabel = new JLabel("Description:");
        descriptionLabel.setBounds(20, 170, 100, 25);
        add(descriptionLabel);

        descriptionArea = new JTextArea();
        descriptionArea.setBounds(130, 170, 250, 100);
        descriptionArea.setLineWrap(true);
        add(descriptionArea);

        addButton = new JButton("Add");
        addButton.setBounds(50, 280, 80, 30);
        add(addButton);

        addButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String courseName = nameField.getText();
                String courseCode = codeField.getText();
                String instructor = instructorField.getText();
                String courseTime = timeField.getText();
                String section = (String) sectionComboBox.getSelectedItem();
                String description = descriptionArea.getText();

                // Save course information
                try (FileWriter writer = new FileWriter("courses.txt", true)) {
                    writer.write("Course Name: " + courseName + "\n");
                    writer.write("Course Code: " + courseCode + "\n");
                    writer.write("Instructor: " + instructor + "\n");
                    writer.write("Course Time: " + courseTime + "\n");
                    writer.write("Section: " + section + "\n");
                    writer.write("Description: " + description + "\n\n");
                    writer.flush();
                    JOptionPane.showMessageDialog(null, "Course added successfully!");
                } catch (IOException ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(null, "Error occurred while saving the course information.");
                }
            }
        });

        editButton = new JButton("Edit");
        editButton.setBounds(150, 280, 80, 30);
        add(editButton);

        editButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null, "Edit functionality to be implemented.");
            }
        });

        removeButton = new JButton("Remove");
        removeButton.setBounds(250, 280, 100, 30);
        add(removeButton);

        removeButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null, "Remove functionality to be implemented.");
            }
        });

        backButton = new JButton("Back");
        backButton.setBounds(150, 350, 80, 30);
        add(backButton);

        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent ae) {
                AdminInterface a13 = new AdminInterface();
                a13.setVisible(true);
                dispose();
            }
        });

        setSize(500, 500);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setVisible(true);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new CourseManagement());
    }
}
