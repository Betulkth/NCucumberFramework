package com.neotech.testbase;

import com.neotech.pages.AddEmpModalPopUpFields;
import com.neotech.pages.DashboardPageElements;
import com.neotech.pages.EmployeeListPageElements;
import com.neotech.pages.LoginPageElements;
import com.neotech.pages.PersonalDetailsPageElements;

public class PageInitializer extends BaseClass {

	public static LoginPageElements loginPage;
	public static DashboardPageElements dashboardPage;
	public static AddEmpModalPopUpFields addEmployeePage;
	public static PersonalDetailsPageElements PersonalDetailsPageElements;
	public static EmployeeListPageElements employeeListPageElements;
	

	public static void initialize() {

		loginPage = new LoginPageElements();
		dashboardPage = new DashboardPageElements();
		addEmployeePage = new AddEmpModalPopUpFields();
		PersonalDetailsPageElements = new PersonalDetailsPageElements();
		employeeListPageElements = new EmployeeListPageElements();

	}

}
