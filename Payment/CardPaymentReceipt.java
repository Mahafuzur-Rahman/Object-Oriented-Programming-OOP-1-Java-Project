import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class CardPaymentReceipt extends JFrame {
    JLabel cardHolderLabel, cardNumberLabel, cvcLabel;
    JButton okButton;

    public CardPaymentReceipt(String cardHolderName, String cardNumber, String cvc) {
        super("Card Payment Receipt");
        this.setSize(400, 300);
        setLocationRelativeTo(null);
        JPanel panel = new JPanel();
        panel.setLayout(null);

        cardHolderLabel = new JLabel("Card Holder Name: " + cardHolderName);
        cardHolderLabel.setBounds(30, 30, 300, 30);
        panel.add(cardHolderLabel);

        cardNumberLabel = new JLabel("Card Number: " + cardNumber);
        cardNumberLabel.setBounds(30, 70, 300, 30);
        panel.add(cardNumberLabel);

        cvcLabel = new JLabel("CVC: " + cvc);
        cvcLabel.setBounds(30, 110, 300, 30);
        panel.add(cvcLabel);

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

    private void savePaymentInfo(String cardHolderName, String cardNumber, String cvc) {
        try (FileWriter writer = new FileWriter("card_payment_details.txt", true)) {
            writer.write("Card Holder Name: " + cardHolderName + "\n");
            writer.write("Card Number: " + cardNumber + "\n");
            writer.write("CVC: " + cvc + "\n");
            writer.write("----------------------------\n");
        } catch (IOException ex) {
            ex.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error occurred while saving payment information!",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            String cardHolderName = "John Doe"; // Replace with actual card holder name
            String cardNumber = "1234 5678 9012 3456"; // Replace with actual card number
            String cvc = "123"; // Replace with actual CVC number
            CardPaymentReceipt receipt = new CardPaymentReceipt(cardHolderName, cardNumber, cvc);
            receipt.setVisible(true);
            receipt.savePaymentInfo(cardHolderName, cardNumber, cvc);
        });
    }
}
