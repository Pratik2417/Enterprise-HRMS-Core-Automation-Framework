package com.hrms.tests.payroll;
import com.hrms.framework.base.BaseHrmsEngine;
import com.hrms.framework.utilities.PayrollMathUtils;
import org.testng.Assert;
import org.testng.annotations.*;

public class PayrollProcessingTest extends BaseHrmsEngine {
    @BeforeMethod public void prepareEngine() { launchPlaywrightSession(); }
    @AfterMethod public void closeEngine() { terminatePlaywrightSession(); }

    @Test
    public void testHighSpeedAutomatedPayrollCalculationAndDeductions() {
        playwrightPage.navigate("https://sandbox.enterprise-hrms.com/payroll-dashboard");
        playwrightPage.fill("input[name='grossSalary']", "10000.00");
        playwrightPage.fill("input[name='providentFund']", "800.00");
        playwrightPage.fill("input[name='professionalTax']", "200.00");
        playwrightPage.click("button#trigger-payroll-run");

        String visualNetSalaryDisplay = playwrightPage.textContent(".salary-net-payout");
        Assert.assertTrue(visualNetSalaryDisplay.contains("7,160.00"), "UI net take home salary field output corrupt.");

        // Mathematical cross-verification validation using internal tax calculation equations
        double theoreticalCalculation = PayrollMathUtils.computeNetTakeHomeSalary(10000.00, 800.00, 200.00);
        Assert.assertEquals(theoreticalCalculation, 7160.00, "Core financial deduction computation variation detected.");
    }
}
