import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.*;

public class Card extends JFrame {
    JPanel panel;
    JLabel datLabel, timeLabel, chnLabel, cnLabel, exdLabel, cvcLabel, amuntLabel, amtwLabel;
    JTextField chnTF, cnTF, cvcTF;
    JButton payBT;

    public Card() {
        super("Card Payment");
        this.setSize(750, 650);
        setLocationRelativeTo(null);
        panel = new JPanel();
        panel.setLayout(null);

        datLabel = new JLabel("Date: 27/12/2023");
        datLabel.setBounds(150, 120, 100, 30);
        panel.add(datLabel);

        timeLabel = new JLabel("Time: 11:00 am");
        timeLabel.setBounds(150, 170, 100, 30);
        panel.add(timeLabel);

        chnLabel = new JLabel("Card Holder Name:");
        chnLabel.setBounds(150, 220, 200, 30);
        panel.add(chnLabel);

        chnTF = new JTextField();
        chnTF.setBounds(280, 220, 200, 30);
        panel.add(chnTF);

        cnLabel = new JLabel("Card Number:");
        cnLabel.setBounds(150, 270, 200, 30);
        panel.add(cnLabel);

        cnTF = new JTextField();
        cnTF.setBounds(280, 270, 200, 30);
        panel.add(cnTF);

        exdLabel = new JLabel("Valid Thru: 04/33");
        exdLabel.setBounds(150, 320, 200, 30);
        panel.add(exdLabel);

        cvcLabel = new JLabel("cvc:");
        cvcLabel.setBounds(370, 320, 200, 30);
        panel.add(cvcLabel);

        cvcTF = new JTextField();
        cvcTF.setBounds(400, 320, 50, 30);
        panel.add(cvcTF);

        amuntLabel = new JLabel("Ammunt:100,000/=");
        amuntLabel.setBounds(150, 370, 200, 30);
        panel.add(amuntLabel);

        amtwLabel = new JLabel("In Word: One lac Taka Only!");
        amtwLabel.setBounds(150, 420, 200, 30);
        panel.add(amtwLabel);

        payBT = new JButton("Pay");
        payBT.setBounds(300, 470, 150, 30);
        payBT.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String cardHolderName = chnTF.getText();
                String cardNumber = cnTF.getText();
                String cvc = cvcTF.getText();

                savePaymentInfo(cardHolderName, cardNumber, cvc);

                JOptionPane.showMessageDialog(null,
                        "Card Holder Name: " + cardHolderName + "\nCard Number: " + cardNumber
                                + "\nCVC: " + cvc + "\nPayment Successful!",
                        "Payment Confirmation", JOptionPane.INFORMATION_MESSAGE);
						CardPaymentReceipt receipt = new CardPaymentReceipt(cardHolderName, cardNumber, cvc);
                receipt.setVisible(true);
                dispose(); // Close the current Card window
						
						
            }
        });
        panel.add(payBT);

        this.add(panel);
    }

    private void savePaymentInfo(String cardHolderName, String cardNumber, String cvc) {
        try (FileWriter writer = new FileWriter("card_payment_info.txt", true)) {
            writer.write("Card Holder Name: " + cardHolderName + "\n");
            writer.write("Card Number: " + cardNumber + "\n");
            writer.write("CVC: " + cvc + "\n");
            writer.write("----------------------------\n");
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Card card = new Card();
            card.setVisible(true);
        });
    }
}
