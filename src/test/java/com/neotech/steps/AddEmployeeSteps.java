package com.neotech.steps;

import java.util.List;
import java.util.Map;

import org.junit.Assert;

import com.neotech.utils.CommonMethods;
import com.neotech.utils.Constants;
import com.neotech.utils.ExcelUtility;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AddEmployeeSteps extends CommonMethods {

	// Hard-coded step
	@When("user enters employee first name and last name")
	public void user_enters_employee_first_name_and_last_name() {

		sendText(addEmployeePage.firstNameBox, "Lionel");
		sendText(addEmployeePage.lastNameBox, "Messi");

	}

	// Parameterized Step
//		@When("user enters employee first name {string} and last name {string}")
//		public void user_enters_employee_first_name_and_last_name(String firstName, String lastName) {
//			sendText(addEmployeePage.firstNameBox, firstName);
//			sendText(addEmployeePage.lastNameBox, lastName);
//		}

	// Hard-coded Validation
	@Then("validate that employee is added successfully")
	public void validate_that_employee_is_added_successfully() {

		waitForVisibility(PersonalDetailsPageElements.fullName);

		String expected = "Lionel Messi";
		String actual = PersonalDetailsPageElements.fullName.getText();

		Assert.assertEquals("The employee name does not match", expected, actual);

	}

	// Parameterized Validation
	@Then("validate that employee {string} is added successfully")
	public void validate_that_employee_is_added_successfully(String expectedName) {

		waitForVisibility(PersonalDetailsPageElements.fullName);

		String actual = PersonalDetailsPageElements.fullName.getText();

		Assert.assertEquals("The employee name does not match", expectedName, actual);

	}

	@When("user clicks on Create Login Details")
	public void user_clicks_on_create_login_details() {

		jsClick(addEmployeePage.toggleSwitch);
	}

	@When("user provides credentials")
	public void user_provides_credentials() {

		sendText(addEmployeePage.usernameBox, "testUsername");
		sendText(addEmployeePage.passwordBox, "test1234567");
		sendText(addEmployeePage.confirmPasswordBox, "test1234567");

	}

	@When("user enters employee {string}, {string} and {string}")
	public void user_enters_employee_and(String first, String middle, String last) {

		sendText(addEmployeePage.firstNameBox, first);
		sendText(addEmployeePage.lastNameBox, last);
		sendText(addEmployeePage.middleNameBox, middle);
	}

	@When("user selects a location {string}")
	public void user_selects_a_location(String location) {

		selectDropdown(addEmployeePage.selectDropdown, location);
	}

	@Then("validate that {string} and {string} is added successfully")
	public void validate_that_and_is_added_successfully(String firstName, String lastName) {

		waitForVisibility(PersonalDetailsPageElements.fullName);

		String expectedName = firstName + " " + lastName;
		String actual = PersonalDetailsPageElements.fullName.getText();

		Assert.assertEquals("The employee name does not match", expectedName, actual);
	}

	@When("user enters employee details and clicks on save and validates it is added")
	public void user_enters_employee_details(DataTable table) {

		System.out.println(table);

		// asLists() method returns a List for every row (including the header)
//	System.out.println(table.asLists());

		// asMaps() method returns a List of Maps for every data row
		// NOT including the header
//	System.out.println(table.asMaps());

		List<Map<String, String>> employeeList = table.asMaps();

		for (Map<String, String> emp : employeeList) {

			System.out.println(emp);

			String fName = emp.get("FirstName");
			String mName = emp.get("MiddleName");
			String lName = emp.get("LastName");

			sendText(addEmployeePage.firstNameBox, fName);
			sendText(addEmployeePage.middleNameBox, mName);
			sendText(addEmployeePage.lastNameBox, lName);

			selectDropdown(addEmployeePage.selectDropdown, "New York Sales Office");
			wait(1);

			jsClick(addEmployeePage.saveBtn);

			waitForVisibility(PersonalDetailsPageElements.fullName);

			String expectedName = fName + " " + lName;
			String actual = PersonalDetailsPageElements.fullName.getText();

			Assert.assertEquals("The employee name does not match", expectedName, actual);

			// Before the next iteration
			// We need to go to Add Employee page again

			wait(1);
			click(dashboardPage.addEmp);
			// waitForVisibility(dashboardPage.addEmpModalPopUp);
		}

	}
	
	@When("user enters employee data from {string} Excel sheet and saves the employee")
	public void user_enters_employee_data_from_excel_sheet_and_saves_the_employee(String sheetName) {
	  
		//read the data from excel
		String path = Constants.DATA_FILEPATH + "Excel.xlsx";
		
		List<Map<String, String>> excelData = ExcelUtility.excelIntoListOfMaps(path, sheetName);
		
		// for each employee data
		
		for(Map<String, String> emp : excelData) {
			
			String fname = emp.get("FirstName");
			String lname = emp.get("LastName");
			String location = emp.get("Location");
			String usern = emp.get("Username");
			String password = emp.get("Password");
			
			sendText(addEmployeePage.firstNameBox, fname);
			sendText(addEmployeePage.lastNameBox, lname);
			selectDropdown(addEmployeePage.selectDropdown, location);
			jsClick(addEmployeePage.toggleSwitch);
			sendText(addEmployeePage.usernameBox, usern);
			sendText(addEmployeePage.passwordBox, password);
			click(addEmployeePage.firstNameBox);
			jsClick(addEmployeePage.saveBtn);
			
			waitForVisibility(PersonalDetailsPageElements.personalDetails);
			
			// Assert the employee was added
			
			String expectedName = fname + " " + lname;
			String actualName = PersonalDetailsPageElements.fullName.getText();
			
			Assert.assertEquals("Employee NOT added!", expectedName, actualName);
			
			// At this point we have added an employee, but we RE IN A FOR LOOP
			// At the next iteration we should add another employee, so we need the click on add employee again
			
			click(dashboardPage.addEmp);
			wait(1);
		}
		
		
		
		
		
		
		
		
		
		
	}

}
