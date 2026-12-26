package com.example.HrNexusProject.security;

import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import com.example.HrNexusProject.Enum.Permissions;

public class RoleBasedPermissions {
		public static Map<Role,Set<Permissions>>getRoleBasedPermision(){
		
		Map<Role,Set<Permissions>>permission= new HashMap<>();
		
		//ADMIN Role
		permission.put(Role.ADMIN, new HashSet<Permissions>(Arrays.asList(
				                             Permissions.CREATE_EMPLOYEE,
				                             Permissions.UPDATE_EMPLOYEE,
				                             Permissions.VIEW_EMPLOYEE,
				                             Permissions.DELETE_EMPLOYEE,
				                             Permissions.UPLOAD_DOCUMENTS,
				                             Permissions.APPLY_LEAVE,
				                             Permissions.APPLY_WFH,
				                             Permissions.CHECK_IN,
				                             Permissions.CHECK_OUT,
				                             Permissions.VIEW_ATTENDANCE,
				                             Permissions.VIEW_PAYROLL,
				                             Permissions.DOWNLOAD_PAYSLIP,
				                             Permissions.VIEW_PERFORMANCE,
				                             Permissions.MANAGE_USERS,
				                             Permissions.MANAGE_ROLES,
				                             Permissions.VIEW_ANALYTICS,
				                             Permissions.MANAGE_PERMISSION)));
		//HR Role
		permission.put(Role.HR, new HashSet<Permissions>(Arrays.asList(
				                            Permissions.CREATE_EMPLOYEE,
				                            Permissions.UPDATE_EMPLOYEE,
				                            Permissions.VIEW_EMPLOYEE,
				                            Permissions.UPLOAD_DOCUMENTS,
				                            Permissions.APPLY_LEAVE,
				                            Permissions.APPLY_WFH,
				                            Permissions.REJET_LEAVE,
				                            Permissions.REJECT_WFH,
				                            Permissions.VIEW_LEAVES,
				                            Permissions.VIEW_ATTENDANCE,
				                            Permissions.MANGE_ATTENDANCE,
				                            Permissions.VIEW_PAYROLL,
				                            Permissions.DOWNLOAD_PAYSLIP,
				                            Permissions.CREATE_EMPLOYEE,
				                            Permissions.REVIEW_EMPLOYEE_PERFERMANCE,
				                            Permissions.VIEW_PERFORMANCE,
				                            Permissions.CHECK_IN,
				                            Permissions.CHECK_OUT,
				                            Permissions.VIEW_ANALYTICS)));
		//MANAGER Role
				permission.put(Role.MANAGER, new HashSet<Permissions>(Arrays.asList(
						                            Permissions.VIEW_EMPLOYEE,
						                            Permissions.CHECK_IN,
						                            Permissions.CHECK_OUT,
						                            Permissions.APPLY_LEAVE,
						                            Permissions.APPLY_WFH,
						                            Permissions.REJET_LEAVE,
						                            Permissions.REJECT_WFH,
						                            Permissions.VIEW_LEAVES,
						                            Permissions.VIEW_ATTENDANCE,
						                            Permissions.DOWNLOAD_PAYSLIP,
						                            Permissions.REVIEW_EMPLOYEE_PERFERMANCE,
						                            Permissions.VIEW_PERFORMANCE,
						                            Permissions.VIEW_ANALYTICS)));
		//Employee Role
		permission.put(Role.EMPLOYEE, new HashSet<Permissions>(Arrays.asList(
				                            Permissions.APPLY_LEAVE,
				                            Permissions.APPLY_WFH,
				                            Permissions.CHECK_IN,
				                            Permissions.CHECK_OUT,
				                            Permissions.VIEW_ATTENDANCE,
				                            Permissions.DOWNLOAD_PAYSLIP,
				                            Permissions.UPLOAD_DOCUMENTS,
				                            Permissions.VIEW_PERFORMANCE)));
		
		return permission;
	}
}