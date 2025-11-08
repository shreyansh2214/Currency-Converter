import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.text.DecimalFormat;

public class CurrencyConverter extends JFrame implements ActionListener {

    // UI Components
    private JComboBox<String> fromCurrency, toCurrency;
    private JTextField amountField;
    private JLabel resultLabel;
    private JButton convertButton, clearButton;

    // Conversion rates (base: 1 USD)
    private final double INR = 83.10;
    private final double EUR = 0.91;
    private final double GBP = 0.78;
    private final double USD = 1.00;
    private final double JPY = 153.50;

    public CurrencyConverter() {
        setTitle("💱 Currency Converter");
        setSize(400, 320);
        setLayout(new BorderLayout(10, 10));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Title Label
        JLabel title = new JLabel("Currency Converter", JLabel.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 20));
        title.setBorder(BorderFactory.createEmptyBorder(15, 0, 10, 0));
        add(title, BorderLayout.NORTH);

        // Center Panel
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new GridLayout(5, 2, 10, 10));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        // Components
        centerPanel.add(new JLabel("From:"));
        fromCurrency = new JComboBox<>(new String[]{"USD", "INR", "EUR", "GBP", "JPY"});
        centerPanel.add(fromCurrency);

        centerPanel.add(new JLabel("To:"));
        toCurrency = new JComboBox<>(new String[]{"INR", "USD", "EUR", "GBP", "JPY"});
        centerPanel.add(toCurrency);

        centerPanel.add(new JLabel("Amount:"));
        amountField = new JTextField();
        centerPanel.add(amountField);

        centerPanel.add(new JLabel("Converted Amount:"));
        resultLabel = new JLabel("—");
        resultLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        centerPanel.add(resultLabel);

        add(centerPanel, BorderLayout.CENTER);

        // Buttons
        JPanel buttonPanel = new JPanel();
        convertButton = new JButton("Convert");
        clearButton = new JButton("Clear");
        convertButton.addActionListener(this);
        clearButton.addActionListener(this);
        buttonPanel.add(convertButton);
        buttonPanel.add(clearButton);
        add(buttonPanel, BorderLayout.SOUTH);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == convertButton) {
            try {
                double amount = Double.parseDouble(amountField.getText());
                String from = (String) fromCurrency.getSelectedItem();
                String to = (String) toCurrency.getSelectedItem();
                double convertedAmount = convertCurrency(amount, from, to);

                DecimalFormat df = new DecimalFormat("0.00");
                resultLabel.setText(df.format(convertedAmount) + " " + to);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid number!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        } else if (e.getSource() == clearButton) {
            amountField.setText("");
            resultLabel.setText("—");
        }
    }

    // Conversion Logic
    private double convertCurrency(double amount, String from, String to) {
        // Convert 'from' currency to USD first
        double amountInUSD = amount / getRate(from);
        // Then convert USD to 'to' currency
        return amountInUSD * getRate(to);
    }

    private double getRate(String currency) {
        switch (currency) {
            case "INR":
                return INR;
            case "EUR":
                return EUR;
            case "GBP":
                return GBP;
            case "JPY":
                return JPY;
            default:
                return USD;
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CurrencyConverter app = new CurrencyConverter();
            app.getContentPane().setBackground(Color.WHITE);
            app.setVisible(true);
        });
    }
}
