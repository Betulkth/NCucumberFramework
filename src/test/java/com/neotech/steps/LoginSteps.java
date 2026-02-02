package com.neotech.steps;

import java.util.List;
import java.util.Map;

import org.junit.Assert;

import com.neotech.utils.CommonMethods;
import com.neotech.utils.ConfigsReader;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginSteps extends CommonMethods {

	@When("I enter a valid username")
	public void i_enter_a_valid_username() {

		sendText(loginPage.usernameBox, ConfigsReader.getProperty("username"));
	}

	@When("I enter a valid password")
	public void i_enter_a_valid_password() {

		sendText(loginPage.passwordBox, ConfigsReader.getProperty("password"));
	}

	@When("I click on the submit button")
	public void i_click_on_the_submit_button() {

		click(loginPage.loginBtn);
	}

	@Then("I validate that I am logged in")
	public void i_validate_that_i_am_logged_in() {

		String expected = "Jacqueline White";
		String actual = dashboardPage.accountName.getText();

		if (expected.equals(actual)) {

			System.out.println("Test passed");

		} else {

			System.out.println("Test failed");
		}

	}

	@When("I enter an invalid password")
	public void i_enter_an_invalid_password() {

		sendText(loginPage.passwordBox, "WrongPassword!");
	}

	@Then("I validate that Invalid credentials is displayed")
	public void i_validate_that_invalid_credentials_is_displayed() {

		String expected = "Invalid Credentials";
		String actual = loginPage.wrongPasswordError.getText();

		if (expected.equals(actual)) {

			System.out.println("Test passed");

		} else {

			System.out.println("Test failed");
		}
	}

	@When("User enters login info {string} and {string}")
	public void user_enters_login_info_and(String username, String password) {

		sendText(loginPage.usernameBox, username);
		sendText(loginPage.passwordBox, password);

	}

	@When("User clicks on login button")
	public void user_clicks_on_login_button() {

		click(loginPage.loginBtn);

	}

	@Then("Welcome {string} message is displayed")
	public void welcome_message_is_displayed(String accountName) {

		String actual = dashboardPage.accountName.getText();

		Assert.assertEquals("The account name does not match", accountName, actual);
	}

	@When("User enters username and password clicks on login button")
	public void user_enters_username_and_password_clicks_on_login_button(DataTable employees) {

		// for every row in employees datatable:
		// send login credentials
		// click login button
		// verify the employee name
		// logout

		// convert the datatable into List of Maps object
		List<Map<String, String>> employeeList = employees.asMaps();

		for (Map<String, String> employee : employeeList) {
			System.out.println(
					"Loggin in with: " + employee.get("username") + " and password: " + employee.get("password"));

			sendText(loginPage.usernameBox, employee.get("username"));
			sendText(loginPage.passwordBox, employee.get("password"));
			click(loginPage.loginBtn);

			// verify
			String actualName = dashboardPage.accountName.getText();
			Assert.assertEquals("The account name does not match", employee.get("employeeName"), actualName);

			// logout
			click(dashboardPage.accountMenu);
			click(dashboardPage.logout);
		}

	}
}