import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Registration extends JFrame implements ActionListener {
    JLabel creditLimitLabel, deadlineLabel;
    JButton nextBtn;

    public Registration() {
        super("Warning!");
        this.setSize(800, 450);
        this.setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
 
        JPanel panel = new JPanel();
        panel.setLayout(null);

        creditLimitLabel = new JLabel("You can take 6 credits for the next semester.");
        creditLimitLabel.setBounds(50, 30, 300, 30);
        panel.add(creditLimitLabel);

        deadlineLabel = new JLabel("Deadline is 29 December.");
        deadlineLabel.setBounds(50, 60, 200, 30);
        panel.add(deadlineLabel);

        nextBtn = new JButton("Next");
        nextBtn.setBounds(300, 360, 200, 30);
		nextBtn.addActionListener(this);
        panel.add(nextBtn);

        this.add(panel);
    }

    public JButton getNextBtn() {
        return nextBtn;
    }
public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == nextBtn) {
            CourseTaking c1 = new CourseTaking();
            c1.setVisible(true);
		this.setVisible(false);
		}
    
}
}