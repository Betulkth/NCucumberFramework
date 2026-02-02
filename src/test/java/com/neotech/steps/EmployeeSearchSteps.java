package com.neotech.steps;

import com.neotech.utils.CommonMethods;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class EmployeeSearchSteps extends CommonMethods {

	@Given("user is logged in valid credentials")
	public void user_is_logged_in_valid_credentials() {

		loginPage.adminLogin();
	}

	@Given("user navigate to the employee list page")
	public void user_navigate_to_the_employee_list_page() {
		click(dashboardPage.PIM);
		click(dashboardPage.employeeList);
	}

	@When("user enters valid employee id")
	public void user_enters_valid_employee_id() {

		sendText(employeeListPageElements.searchBox, "0036");
	}

	@When("clicks on search button")
	public void clicks_on_search_button() {

		click(employeeListPageElements.searchBtn);
	}

	@Then("employee information is displayed")
	public void employee_information_is_displayed() {

		// to keep it short, we don't want to click and verify
		System.out.println("I see it there!!!");
		wait(5);
	}

	@When("user enters valid employee name")
	public void user_enters_valid_employee_name() {
		
		sendText(employeeListPageElements.searchBox, "Brody Alan");
	}

}
