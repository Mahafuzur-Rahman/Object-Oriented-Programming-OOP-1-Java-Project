import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.FileWriter;
import java.io.IOException;

public class CourseTaking extends JFrame implements ActionListener {
    private JCheckBox mathSectionA, mathSectionB, physicsSectionC, physicsSectionD, chemistrySectionE, chemistrySectionF;
    private JButton confirmRegistrationBtn;

    private int totalCreditsSelected = 0;

    public CourseTaking() {
        super("Course Selection Interface");
        this.setSize(500, 300);
        setLocationRelativeTo(null);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        mathSectionA = new JCheckBox("Math - Section A (8-10 AM)");
        mathSectionB = new JCheckBox("Math - Section B (10-12 AM)");
        physicsSectionC = new JCheckBox("Physics - Section C (10-12 AM)");
        physicsSectionD = new JCheckBox("Physics - Section D (8-10 AM)");
        chemistrySectionE = new JCheckBox("Chemistry - Section E (2-4 PM)");
        chemistrySectionF = new JCheckBox("Chemistry - Section F (4-6 PM)");

        panel.add(mathSectionA);
        panel.add(mathSectionB);
        panel.add(physicsSectionC);
        panel.add(physicsSectionD);
        panel.add(chemistrySectionE);
        panel.add(chemistrySectionF);

        confirmRegistrationBtn = new JButton("Confirm Registration");
        panel.add(confirmRegistrationBtn);

        this.add(panel);

        confirmRegistrationBtn.addActionListener(this);
    }

    private void saveRegistrationToFile() {
        try {
            FileWriter writer = new FileWriter("registration_info.txt");

            // Logic to save selected courses and credits...
            
            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == confirmRegistrationBtn) {
            int selectedMathSections = (mathSectionA.isSelected() ? 1 : 0) + (mathSectionB.isSelected() ? 1 : 0);
            int selectedPhysicsSections = (physicsSectionC.isSelected() ? 1 : 0) + (physicsSectionD.isSelected() ? 1 : 0);
            int selectedChemistrySections = (chemistrySectionE.isSelected() ? 1 : 0) + (chemistrySectionF.isSelected() ? 1 : 0);

            if (selectedMathSections > 1 || selectedPhysicsSections > 1 || selectedChemistrySections > 1) {
                JOptionPane.showMessageDialog(null, "You can select only one section per subject.", "Error", JOptionPane.ERROR_MESSAGE);
            } else if ((mathSectionA.isSelected() && physicsSectionD.isSelected()) || (mathSectionB.isSelected() && physicsSectionC.isSelected())) {
                JOptionPane.showMessageDialog(null, "Time clash between Math and Physics sections.", "Error", JOptionPane.ERROR_MESSAGE);
            } else {
                totalCreditsSelected = selectedMathSections + selectedPhysicsSections + selectedChemistrySections;
                if (totalCreditsSelected > 2) {
                    JOptionPane.showMessageDialog(null, "You can't take more than 6 credits.", "Error", JOptionPane.ERROR_MESSAGE);
                } else {
                    saveRegistrationToFile();
                    JOptionPane.showMessageDialog(null, "Registration Confirmed and Saved!", "Success", JOptionPane.INFORMATION_MESSAGE);
                    Payment p1 = new Payment();
                    p1.setVisible(true);
                    this.setVisible(false);
                }
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CourseTaking courseTaking = new CourseTaking();
            courseTaking.setVisible(true);
        });
    }
}
