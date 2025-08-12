import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class Project extends JFrame implements ActionListener {
    JLabel nameLabel, idLabel, creditCompletedLabel, coursesCompletedLabel;
    JTextArea coursesTextArea;
    JButton goToRegistrationBtn;

    public Project(String name, String id) {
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

        goToRegistrationBtn = new JButton("Go to Registration");
        goToRegistrationBtn.setBounds(300, 360, 200, 30);
		goToRegistrationBtn.addActionListener(this);
        panel.add(goToRegistrationBtn);

        this.add(panel);

        setCourseDetails();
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
	
	public void actionPerformed(ActionEvent ae)
	{
		if(ae.getSource()==goToRegistrationBtn)
		{
           Registration r2 = new Registration();
                r2.setVisible(true);
			this.setVisible(false);
    
}
	}
}	