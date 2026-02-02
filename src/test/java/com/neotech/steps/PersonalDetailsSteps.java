package com.neotech.steps;

import java.util.List;

import org.openqa.selenium.WebElement;

import com.neotech.utils.CommonMethods;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class PersonalDetailsSteps extends CommonMethods {

	@Given("user is logged in with valid credentials")
	public void user_is_logged_in_with_valid_credentials() {

		loginPage.adminLogin();
	}

	@Given("user navigates to AddEmployee page")
	public void user_navigates_to_add_employee_page() {

		click(dashboardPage.PIM);
		click(dashboardPage.addEmp);
		waitForVisibility(addEmployeePage.addEmpPersonalDetails);

	}

	@When("user enters employee first name {string} and last name {string}")
	public void user_enters_employee_first_name_and_last_name(String FirstName, String LastName) {

		sendText(addEmployeePage.firstNameBox, FirstName);
		sendText(addEmployeePage.lastNameBox, LastName);

	}

	@When("user selects a location")
	public void user_selects_a_location() {

		selectDropdown(addEmployeePage.selectDropdown, "HQ - CA, USA");
	}

	@When("user clicks on save button")
	public void user_clicks_on_save_button() {

		click(addEmployeePage.firstNameBox);
		jsClick(addEmployeePage.saveBtn);
		waitForVisibility(PersonalDetailsPageElements.personalDetails);

	}

	@Then("I am able to modify Employee Details {string}, {string}, {string}, {string}, {string}")
	public void i_am_able_to_modify_employee_details(String DriverLicense, String ExpirationDate, String Smoker,
			String Gender, String Nationality) {

		// lets make sure we wait for the elements to show up
		waitForVisibility(PersonalDetailsPageElements.firstName);

		// send driving license number
		sendText(PersonalDetailsPageElements.driverLicence, DriverLicense);

		// click on the smoker box if the employee is a smoker
		if (Smoker.equals("yes")) {

			click(PersonalDetailsPageElements.smokerBox);
		}

		// select gender (select did not work)
		// 1st way: select dropdown
//		selectDropdown(PersonalDetailsPageElements.genderDD, Gender);

		// 2nd way: click and select
//		click(PersonalDetailsPageElements.genderInput);

//		//span[text()='Male'] -> bunu dynamic yapiyoruz, concatenate
//		click(driver.findElement(By.xpath("//span[text()=' " +Gender+ " ' ]")));

		// 3rd way: Best way is using list
		click(PersonalDetailsPageElements.genderInput);

		List<WebElement> genderOptions = PersonalDetailsPageElements.genderOptions;
		clickOnElement(genderOptions, Gender);
		// 1. adim ile ayni sadece list olarak elementi konumlandirdik.

		// click on Nationality
		// because of the unusual order we are specifically listing the elements

		click(PersonalDetailsPageElements.nationalityBox);
		clickOnElement(PersonalDetailsPageElements.nationOptions, Nationality);

		// set the expiration date bc date format is not matching
		sendText(PersonalDetailsPageElements.licExpInput, ExpirationDate);

		// wait(5)

		// our incoming format : 2024-02-08
		// I want year, month, day seperate

		String[] dateParts = ExpirationDate.split("-");

//      ["2024", "02", "08"]	

		// click on the year
		click(PersonalDetailsPageElements.licExpYearInput);
		clickOnElement(PersonalDetailsPageElements.licExpYearOptions, dateParts[0]);

		// click on the month
		click(PersonalDetailsPageElements.licExpMonthInput);

		// from 05 as a String --> int 5 -> parsing
		int month = Integer.parseInt(dateParts[1]);

		click(PersonalDetailsPageElements.licExpMonthOptions.get(month - 1));
		// -1 bc of the index starts from 0

		// select the day
		int day = Integer.parseInt(dateParts[2]);
		// day -> integer, onu stringe cevirmek icin concatenate yapiyoruz
		// int + string -> string
		selectCalendarDate(PersonalDetailsPageElements.licExpDays, day + "");

		wait(5);
	}

	@Then("I click on Personal Details Save")
	public void i_click_on_personal_details_save() {

		jsClick(PersonalDetailsPageElements.firstSaveBtn);

	}
}
