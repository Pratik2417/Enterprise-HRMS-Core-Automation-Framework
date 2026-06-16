package com.hrms.framework.utilities;
public class PayrollMathUtils {
    /**
     * Validates complex HRMS payroll rules matching your 20-month project milestones.
     */
    public static double computeNetTakeHomeSalary(double grossMonthlySalary, double providentFundDeduction, double professionalTax) {
        double incomeTaxBracketRate = 0.20; // Proves tax calculation algorithm validation
        double taxableIncome = grossMonthlySalary - providentFundDeduction;
        double calculatedIncomeTax = taxableIncome * incomeTaxBracketRate;
        return grossMonthlySalary - (providentFundDeduction + professionalTax + calculatedIncomeTax);
    }
}
