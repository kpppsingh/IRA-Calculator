/*
 * Project Title: IRA Retirement Account Calculator
 * Course: CSCI 185
 * Contributor: Kawarpal Singh
 * Date of Last Contribution: 2026-05-12
 */

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class IRACalculatorFrame extends JFrame implements ActionListener {

    private IRAInputPanel inputPanel;
    private IRAChartPanel traditionalPanel;
    private IRAChartPanel rothPanel;

    private JLabel tradSummary = new JLabel("Traditional IRA: —");
    private JLabel rothSummary = new JLabel("Roth IRA: —");

    private TraditionalIRAEngine traditionalEngine = new TraditionalIRAEngine();
    private RothIRAEngine rothEngine = new RothIRAEngine();

    public IRACalculatorFrame() {
        super("IRA Retirement Account Calculator");

        inputPanel       = new IRAInputPanel(this);
        traditionalPanel = new IRAChartPanel("Traditional IRA");
        rothPanel        = new IRAChartPanel("Roth IRA");

        layoutComponents();

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        pack();
        setLocationRelativeTo(null);
    }

    private void layoutComponents() {
        JPanel summaryPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 30, 5));
        summaryPanel.setBorder(BorderFactory.createTitledBorder("Summary"));
        summaryPanel.add(tradSummary);
        summaryPanel.add(rothSummary);

        JPanel chartsPanel = new JPanel(new GridLayout(2, 1, 5, 5));
        chartsPanel.add(traditionalPanel);
        chartsPanel.add(rothPanel);

        JPanel rightPanel = new JPanel(new BorderLayout(5, 5));
        rightPanel.add(summaryPanel, BorderLayout.NORTH);
        rightPanel.add(chartsPanel, BorderLayout.CENTER);

        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        mainPanel.add(inputPanel, BorderLayout.WEST);
        mainPanel.add(rightPanel, BorderLayout.CENTER);

        setContentPane(mainPanel);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();

        if (cmd.equals("CALCULATE")) {
            if (!inputPanel.validateInputs()) return;

            double[][] tradResults = traditionalEngine.calculate(
                inputPanel.getStartBalance(), inputPanel.getCurrentAge(),
                inputPanel.getRetireAge(), inputPanel.getAnnualContrib(),
                inputPanel.getReturnRate(), inputPanel.getTaxRate()
            );

            double[][] rothResults = rothEngine.calculate(
                inputPanel.getStartBalance(), inputPanel.getCurrentAge(),
                inputPanel.getRetireAge(), inputPanel.getAnnualContrib(),
                inputPanel.getReturnRate(), inputPanel.getTaxRate()
            );

            traditionalPanel.updateChart(tradResults);
            rothPanel.updateChart(rothResults);

            double tradFinal  = tradResults[tradResults.length - 1][1];
            double rothFinal  = rothResults[rothResults.length - 1][1];
            double totalContrib = tradResults[tradResults.length - 1][2];

            tradSummary.setText(String.format("Traditional IRA — Contributions: $%,.2f  |  Est. Balance: $%,.2f", totalContrib, tradFinal));
            rothSummary.setText(String.format("Roth IRA — Contributions: $%,.2f  |  Est. Balance: $%,.2f", totalContrib, rothFinal));

        } else if (cmd.equals("RESET")) {
            inputPanel.resetToDefaults();
            tradSummary.setText("Traditional IRA: —");
            rothSummary.setText("Roth IRA: —");

        }
    }
}
