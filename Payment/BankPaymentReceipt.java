import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class BankPaymentReceipt extends JFrame {
    JLabel accountLabel, amountLabel;
    JButton okButton;

    public BankPaymentReceipt(String accountNumber, String amount) {
        super("Bank Payment Receipt");
        this.setSize(400, 300);
        setLocationRelativeTo(null);
        JPanel panel = new JPanel();
        panel.setLayout(null);

        accountLabel = new JLabel("Account Number: " + accountNumber);
        accountLabel.setBounds(30, 30, 300, 30);
        panel.add(accountLabel);

        amountLabel = new JLabel("Amount: " + amount);
        amountLabel.setBounds(30, 70, 300, 30);
        panel.add(amountLabel);

        okButton = new JButton("OK");
        okButton.setBounds(150, 150, 100, 30);
        okButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                dispose(); // Close the window on OK button click
				 // Open the LoginGUI window
                SwingUtilities.invokeLater(() -> {
                    LoginGUI loginGUI = new LoginGUI();
                    loginGUI.setVisible(true);
                });
				
				
            }
        });
        panel.add(okButton);

        this.add(panel);
    }

    private void savePaymentInfo(String accountNumber, String amount) {
        try (FileWriter writer = new FileWriter("bank_payment_details.txt", true)) {
            writer.write("Account Number: " + accountNumber + "\n");
            writer.write("Amount: " + amount + "\n");
            writer.write("----------------------------\n");
        } catch (IOException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error occurred while saving payment information!",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            String accountNumber = "1234567890"; // Replace with actual account number
            String amount = "500"; // Replace with actual payment amount
            BankPaymentReceipt receipt = new BankPaymentReceipt(accountNumber, amount);
            receipt.setVisible(true);
            receipt.savePaymentInfo(accountNumber, amount);
        });
    }
}
