package com.hrms.tests.security;
import com.hrms.framework.config.RoleMatrixConfig;
import org.testng.Assert;
import org.testng.annotations.Test;

public class RoleSecurityTest {
    @Test
    public void testEmployeeRoleSecurityBoundaryAccessLevels() {
        // Proves role-based access validation security endpoints testing capabilities
        boolean canEmployeeAccessLeaveModule = RoleMatrixConfig.verifyPermissionState("STANDARD_EMPLOYEE", "/apply-leave");
        boolean canEmployeeAccessPayrollRuns = RoleMatrixConfig.verifyPermissionState("STANDARD_EMPLOYEE", "/run-payroll");

        Assert.assertTrue(canEmployeeAccessLeaveModule, "Security configuration error: Standard employee blocked from leave applications.");
        Assert.assertFalse(canEmployeeAccessPayrollRuns, "Security breach: Standard employee has authorization to run global corporate payroll engines.");
    }
}
