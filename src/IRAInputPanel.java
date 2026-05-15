/*
 * Project Title: IRA Retirement Account Calculator
 * Course: CSCI 185
 * Contributor: Kawarpal Singh
 * Date of Last Contribution: 2026-05-12
 */

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class IRAInputPanel extends JPanel implements Validatable {

    private JTextField startBalanceField  = new JTextField("0", 10);
    private JTextField currentAgeField    = new JTextField("25", 10);
    private JTextField retireAgeField     = new JTextField("65", 10);
    private JTextField annualContribField = new JTextField("3000", 10);
    private JTextField returnRateField    = new JTextField("7", 10);
    private JTextField taxRateField       = new JTextField("22", 10);

    private JCheckBox maximizeContrib = new JCheckBox("Maximize Contribution ($7,000/yr)");

    private JButton calculateButton = new JButton("Calculate");
    private JButton resetButton     = new JButton("Reset");

    public IRAInputPanel(ActionListener listener) {
        calculateButton.setActionCommand("CALCULATE");
        resetButton.setActionCommand("RESET");
        calculateButton.addActionListener(listener);
        resetButton.addActionListener(listener);

        maximizeContrib.addActionListener(e -> {
            if (maximizeContrib.isSelected()) {
                annualContribField.setText("7000");
                annualContribField.setEditable(false);
            } else {
                annualContribField.setEditable(true);
            }
        });

        layoutComponents();
    }

    private void layoutComponents() {
        setBorder(BorderFactory.createTitledBorder("IRA Inputs"));
        setLayout(new GridLayout(9, 2, 5, 5));

        add(new JLabel("Starting Balance ($):")); add(startBalanceField);
        add(new JLabel("Current Age:"));          add(currentAgeField);
        add(new JLabel("Retirement Age:"));       add(retireAgeField);
        add(new JLabel("Annual Contribution ($):")); add(annualContribField);
        add(new JLabel("Expected Return Rate (%):")); add(returnRateField);
        add(new JLabel("Marginal Tax Rate (%) [Roth]:")); add(taxRateField);
        add(maximizeContrib); add(new JLabel(""));
        add(calculateButton); add(resetButton);
    }

    @Override
    public boolean validateInputs() {
        try {
            double balance = Double.parseDouble(startBalanceField.getText());
            if (balance < 0) throw new NumberFormatException("Starting balance cannot be negative.");

            int curAge = Integer.parseInt(currentAgeField.getText());
            int retAge = Integer.parseInt(retireAgeField.getText());
            if (curAge >= retAge) throw new NumberFormatException("Retirement age must be greater than current age.");

            double contrib = Double.parseDouble(annualContribField.getText());
            if (contrib < 0) throw new NumberFormatException("Annual contribution cannot be negative.");
            if (contrib > IRAEngine.IRA_LIMIT) throw new NumberFormatException("Annual contribution cannot exceed $7,000 (IRS limit).");

            Double.parseDouble(returnRateField.getText());
            Double.parseDouble(taxRateField.getText());

            return true;
        } catch (NumberFormatException e) {
            String msg = e.getMessage() != null ? e.getMessage() : "Invalid input. Please check your fields.";
            JOptionPane.showMessageDialog(this, msg, "Invalid Input", JOptionPane.ERROR_MESSAGE);
            return false;
        }
    }

    public void resetToDefaults() {
        startBalanceField.setText("0");
        currentAgeField.setText("25");
        retireAgeField.setText("65");
        annualContribField.setText("3000");
        annualContribField.setEditable(true);
        returnRateField.setText("7");
        taxRateField.setText("22");
        maximizeContrib.setSelected(false);
    }

    // Getters
    public double getStartBalance()  { return Double.parseDouble(startBalanceField.getText()); }
    public int    getCurrentAge()    { return Integer.parseInt(currentAgeField.getText()); }
    public int    getRetireAge()     { return Integer.parseInt(retireAgeField.getText()); }
    public double getAnnualContrib() { return Double.parseDouble(annualContribField.getText()); }
    public double getReturnRate()    { return Double.parseDouble(returnRateField.getText()); }
    public double getTaxRate()       { return Double.parseDouble(taxRateField.getText()); }
}
