/*
 * Project Title: IRA Retirement Account Calculator
 * Course: CSCI 185
 * Contributor: Kawarpal Singh
 * Date of Last Contribution: 2026-05-12
 */

import java.util.ArrayList;

// Abstract base class — shared IRA compounding logic
abstract class IRAEngine {

    // IRS 2024 annual IRA contribution limit
    public static final double IRA_LIMIT = 7000.0;

    // Returns rows of {age, totalBalance, totalContributions}
    public double[][] calculate(double startBalance, int currentAge, int retireAge,
                                 double annualContrib, double returnRate, double taxRate) {

        ArrayList<double[]> results = new ArrayList<>();
        double monthlyRate  = returnRate / 100.0 / 12.0;
        double balance      = startBalance;
        double totalContrib = 0;

        for (int age = currentAge; age <= retireAge; age++) {
            double monthlyContrib = annualContrib / 12.0;

            for (int m = 0; m < 12; m++) {
                balance = (balance + monthlyContrib) * (1 + monthlyRate);
            }

            totalContrib += annualContrib;
            results.add(new double[]{ age, applyTax(balance, taxRate), totalContrib });
        }

        return results.toArray(new double[0][]);
    }

    protected abstract double applyTax(double balance, double taxRate);
}

// Traditional IRA — pre-tax contributions, no adjustment on growth
class TraditionalIRAEngine extends IRAEngine {
    @Override
    protected double applyTax(double balance, double taxRate) {
        return balance;
    }
}

// Roth IRA — after-tax contributions
class RothIRAEngine extends IRAEngine {
    @Override
    protected double applyTax(double balance, double taxRate) {
        return balance * (1.0 - taxRate / 100.0);
    }
}
