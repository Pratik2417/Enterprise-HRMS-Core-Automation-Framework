package com.hrms.framework.config;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class RoleMatrixConfig {
    private static final Map<String, List<String>> accessPermissions = new HashMap<>();

    static {
        accessPermissions.put("STANDARD_EMPLOYEE", List.of("/view-profile", "/apply-leave", "/view-payslip"));
        accessPermissions.put("HR_MANAGER", List.of("/view-profile", "/apply-leave", "/view-payslip", "/onboard-employee", "/run-payroll", "/terminate-employee"));
    }

    public static boolean verifyPermissionState(String userRole, String targetEndpoint) {
        return accessPermissions.containsKey(userRole) && accessPermissions.get(userRole).contains(targetEndpoint);
    }
}
