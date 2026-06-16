package com.hrms.tests.functional;
import com.hrms.framework.base.BaseHrmsEngine;
import com.hrms.framework.pages.HrmsLifecyclePages;
import com.hrms.framework.utilities.HrmsDbVerifier;
import org.testng.Assert;
import org.testng.annotations.*;

public class HrmsCoreWorkflowsTest extends BaseHrmsEngine {
    @BeforeMethod public void setupEnv() { launchSeleniumSession(); seleniumDriver.get("https://sandbox.enterprise-hrms.com/login"); }
    @AfterMethod public void cleanEnv() { terminateSeleniumSession(); }

    @Test
    public void testEmployeeLifecycleOnboardingWorkflow() {
        HrmsLifecyclePages hrmsApp = new HrmsLifecyclePages(seleniumDriver);
        
        hrmsApp.navigateToEmployeeManagement();
        hrmsApp.inputOnboardingParameters("Marie Curie", "8500.00");
        
        Assert.assertTrue(hrmsApp.readOperationSystemBannerText().contains("SYS_PROVISION_COMPLETE"));

        // Backend database compliance assertion
        String dbState = HrmsDbVerifier.getEmployeeLifecycleStatus("EMP-90211");
        Assert.assertEquals(dbState, "ACTIVE_ONBOARDED", "Database record state failed to reflect onboarding transaction execution.");
    }
}
