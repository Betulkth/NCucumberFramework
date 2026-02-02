package com.neotech.steps;

import com.neotech.utils.CommonMethods;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;

public class AddEmployeeHWSteps extends CommonMethods {

	@Given("Admin is logged in with valid credentials")
	public void admin_is_logged_in_with_valid_credentials() {

		loginPage.adminLogin();

	}

	@When("Admin navigates to the PIM section")
	public void admin_navigates_to_the_pim_section() {

		click(dashboardPage.PIM);

	}

	@When("Admin clicks on Add Employee button")
	public void admin_clicks_on_add_employee_button() {

		click(dashboardPage.addEmp);

	}

	@When("Admin sees the AddEmployee modal pop up page displayed")
	public void admin_sees_the_add_employee_modal_pop_up_page_displayed() {

		waitForVisibility(addEmployeePage.addEmpPersonalDetails);

	}

	@Given("Admin enters firstname")
	public void admin_enters_firstname() {

		sendText(addEmployeePage.firstNameBox, "Test");

	}

	@When("Admin enters lastname")
	public void admin_enters_lastname() {

		sendText(addEmployeePage.lastNameBox, "Test");

	}

	@When("Admin selects a location")
	public void admin_selects_a_location() {

		selectDropdown(addEmployeePage.selectDropdown, "HQ - CA, USA");

	}

	@When("Admin clicks on the save button")
	public void admin_clicks_on_the_save_button() {

		click(addEmployeePage.firstNameBox);
		jsClick(addEmployeePage.saveBtn);

	}

	@Then("Admin validates the employee added successfully")
	public void admin_validates_the_employee_added_successfully() {

		waitForVisibility(PersonalDetailsPageElements.personalDetails);
		String actualName = "Test";
		String expectedName = PersonalDetailsPageElements.firstName.getText();

		Assert.assertEquals(actualName, expectedName, "Employee could NOT saved!!");

	}

	@When("Admin leaves the Employee Id field empty")
	public void admin_leaves_the_employee_id_field_empty() {

		sendText(addEmployeePage.empIDbox, "");

	}

	@Then("Admin clicks on Create Login Details")
	public void admin_clicks_on_create_login_details() {

		jsClick(addEmployeePage.toggleSwitch);

	}

	@Then("Admin enters username")
	public void admin_enters_username() {

		sendText(addEmployeePage.usernameBox, "test123test123");
	}

	@Then("Admin enters password")
	public void admin_enters_password() {

		sendText(addEmployeePage.passwordBox, "testtest999");

	}

	@Then("Admin enters confirmpassword")
	public void admin_enters_confirmpassword() {

		sendText(addEmployeePage.confirmPasswordBox, "testtest999");

	}

	@Then("Admin clicks on the save button in the credentials page")
	public void admin_clicks_on_the_save_button_in_the_credentials_page() {
		
		click(addEmployeePage.firstNameBox);
		jsClick(addEmployeePage.saveBtn);
	}

}
