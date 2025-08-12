import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.FileWriter;
import java.io.IOException;

public class Payment extends JFrame implements ActionListener {
    JPanel panel;
    JLabel categoryLabel, optionsLabel;
    JRadioButton creditCard, debitCard, bank;
    JRadioButton visa, master, visaDebit, masterDebit, agraniBank, dhakaBank, bracBank;
    ButtonGroup categoryGroup, cardGroup, debitGroup, bankGroup;
    JButton nextButton;

    public Payment() {
        super("Payment Method");
        this.setSize(800, 500);
        setLocationRelativeTo(null);
        panel = new JPanel();
        panel.setLayout(null);

        categoryLabel = new JLabel("Select a category:");
        categoryLabel.setBounds(50, 50, 150, 30);
        panel.add(categoryLabel);

        creditCard = new JRadioButton("Credit Card");
        creditCard.setBounds(50, 80, 120, 30);
        creditCard.addActionListener(this);
        panel.add(creditCard);

        debitCard = new JRadioButton("Debit Card");
        debitCard.setBounds(50, 110, 120, 30);
        debitCard.addActionListener(this);
        panel.add(debitCard);

        bank = new JRadioButton("Bank");
        bank.setBounds(50, 140, 120, 30);
        bank.addActionListener(this);
        panel.add(bank);

        categoryGroup = new ButtonGroup();
        categoryGroup.add(creditCard);
        categoryGroup.add(debitCard);
        categoryGroup.add(bank);

        optionsLabel = new JLabel("Options:");
        optionsLabel.setBounds(200, 50, 100, 30);
        panel.add(optionsLabel);

        visa = new JRadioButton("Visa Card");
        visa.setBounds(200, 80, 120, 30);

        master = new JRadioButton("Master Card");
        master.setBounds(200, 110, 120, 30);

        cardGroup = new ButtonGroup();
        cardGroup.add(visa);
        cardGroup.add(master);

        visaDebit = new JRadioButton("Visa Debit");
        visaDebit.setBounds(200, 80, 120, 30);

        masterDebit = new JRadioButton("Master Debit");
        masterDebit.setBounds(200, 110, 120, 30);

        debitGroup = new ButtonGroup();
        debitGroup.add(visaDebit);
        debitGroup.add(masterDebit);

        agraniBank = new JRadioButton("Agrani Bank Limited");
        agraniBank.setBounds(200, 80, 200, 30);

        dhakaBank = new JRadioButton("Dhaka Bank Limited");
        dhakaBank.setBounds(200, 110, 200, 30);

        bracBank = new JRadioButton("BRAC Bank Limited");
        bracBank.setBounds(200, 140, 200, 30);

        bankGroup = new ButtonGroup();
        bankGroup.add(agraniBank);
        bankGroup.add(dhakaBank);
        bankGroup.add(bracBank);

        nextButton = new JButton("Next");
        nextButton.setBounds(50, 200, 120, 30);
        nextButton.addActionListener(this);
        panel.add(nextButton);

        this.add(panel);
    }

  
   

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == creditCard) {
            panel.remove(visaDebit);
            panel.remove(masterDebit);
            panel.remove(agraniBank);
            panel.remove(dhakaBank);
            panel.remove(bracBank);
            panel.add(visa);
            panel.add(master);
        } else if (e.getSource() == debitCard) {
            panel.remove(visa);
            panel.remove(master);
            panel.remove(agraniBank);
            panel.remove(dhakaBank);
            panel.remove(bracBank);
            panel.add(visaDebit);
            panel.add(masterDebit);
        } else if (e.getSource() == bank) {
            panel.remove(visa);
            panel.remove(master);
            panel.remove(visaDebit);
            panel.remove(masterDebit);
            panel.add(agraniBank);
            panel.add(dhakaBank);
            panel.add(bracBank);
        }
		if (e.getSource() == nextButton) {
            if (bank.isSelected()) {
                Bank bank = new Bank(); // Replace Bank with your bank interface
                bank.setVisible(true);
                this.setVisible(false);
            } else if (creditCard.isSelected() || debitCard.isSelected()) {
                Card card = new Card(); // Replace Card with your card interface
                card.setVisible(true);
                this.setVisible(false);
            }
        }

        panel.revalidate();
        panel.repaint();
    }

    private void savePaymentInfo(String username, String paymentOption) {
        try {
            FileWriter writer = new FileWriter("payment_info.txt", true);

            writer.write("Username: " + username + "\n");
            writer.write("Selected Payment Option: " + paymentOption + "\n");
            writer.write("---------------------\n");

            writer.close();
        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    // Example method to invoke saving payment information
    public void savePaymentDetails(String username, String paymentOption) {
        savePaymentInfo(username, paymentOption);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            Payment payment = new Payment();
            payment.setVisible(true);
        });
    }
}
