import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class Bank extends JFrame {
    JPanel panel;
    JLabel datLabel, timeLabel, accNumLabel, amountLabel;
    JTextField accNumTF, amountTF;
    JButton payBT;

    public Bank() {
        super("Bank Payment");
        this.setSize(750, 650);
        setLocationRelativeTo(null);
        panel = new JPanel();
        panel.setLayout(null);

        datLabel = new JLabel("Date: 28/12/2023");
        datLabel.setBounds(150, 70, 200, 30);
        panel.add(datLabel);

        timeLabel = new JLabel("Time: 11:00 am");
        timeLabel.setBounds(150, 120, 200, 30);
        panel.add(timeLabel);

        accNumLabel = new JLabel("Account Number:");
        accNumLabel.setBounds(150, 170, 200, 30);
        panel.add(accNumLabel);

        accNumTF = new JTextField();
        accNumTF.setBounds(280, 170, 200, 30);
        panel.add(accNumTF);

        amountLabel = new JLabel("Amount:");
        amountLabel.setBounds(150, 220, 200, 30);
        panel.add(amountLabel);

        amountTF = new JTextField();
        amountTF.setBounds(280, 220, 200, 30);
        panel.add(amountTF);

        payBT = new JButton("Pay");
        payBT.setBounds(300, 270, 150, 30);
        payBT.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String accountNumber = accNumTF.getText();
                String amount = amountTF.getText();

                savePaymentInfo(accountNumber, amount);

                JOptionPane.showMessageDialog(null,
                        "Account Number: " + accountNumber
                                + "\nAmount: " + amount + "\nPayment Successful!",
                        "Payment Confirmation", JOptionPane.INFORMATION_MESSAGE);

                BankPaymentReceipt receipt = new BankPaymentReceipt(accountNumber, amount);
                receipt.setVisible(true);
                dispose(); // Close the current BankPayment window
            }
        });
        panel.add(payBT);

        this.add(panel);
    }

    private void savePaymentInfo(String accountNumber, String amount) {
        try (FileWriter writer = new FileWriter("bank_payment_info.txt", true)) {
            writer.write("Account Number: " + accountNumber + "\n");
            writer.write("Amount: " + amount + "\n");
            writer.write("----------------------------\n");
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Bank bankPayment = new Bank();
            bankPayment.setVisible(true);
        });
    }
}
