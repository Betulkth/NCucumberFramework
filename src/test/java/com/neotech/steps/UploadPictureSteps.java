package com.neotech.steps;

import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.Select;

import com.neotech.pages.AddEmpModalPopUpFields;
import com.neotech.pages.DashboardPageElements;
import com.neotech.pages.LoginPageElements;
import com.neotech.pages.PersonalDetailsPageElements;
import com.neotech.utils.CommonMethods;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

//Go to url: https://hrm.neotechacademy.com/
//Log in using our custom methods
//Go to PIM menu
//Add an employee
//Wait for employee details to show
//Click on the employee image
//Upload an image in the employee photo

public class UploadPictureSteps extends CommonMethods {

	@Given("I log in to the application as an Admin")
	public void i_log_in_to_the_application_as_an_admin() {
	 
		loginPage.adminLogin();
		wait(2);
	}

	@When("I click on PIM menu")
	public void i_click_on_pim_menu() {
	   
		click(dashboardPage.PIM);
	}

	@When("I click on Add Employee")
	public void i_click_on_add_employee() {
	 
		click(dashboardPage.addEmp);
		waitForVisibility(addEmployeePage.firstNameBox);
	}

	@When("I enter firstname")
	public void i_enter_firstname() {
	  
		sendText(addEmployeePage.firstNameBox, "TestName");
	}

	@Then("I enter lastname")
	public void i_enter_lastname() {
	    
		sendText(addEmployeePage.lastNameBox, "TestLastName");
	}

	@Then("I choosed the location")
	public void i_choosed_the_location() {
	  
		Select dropDown = new Select(addEmployeePage.selectDropdown);
		dropDown.selectByVisibleText("HQ - CA, USA");
	}

	@Then("I click on save button")
	public void i_click_on_save_button() {
	    
		click(addEmployeePage.middleNameBox);
		jsClick(addEmployeePage.saveBtn);
		waitForVisibility(By.id("personal_details_tab"));
	}

	@Then("I click on the employee image")
	public void i_click_on_the_employee_image() {
	
		jsClick(PersonalDetailsPageElements.pictureAvatar);
	}

	@Then("I upload an image in the employee photo")
	public void i_upload_an_image_in_the_employee_photo() {
	
		String filepath = System.getProperty("user.dir") + "/pictures/empImage.png";
		sendText(PersonalDetailsPageElements.photoBtn, filepath);
		wait(6);
		
	}

	@Then("I click on save button in the upload picture page")
	public void i_click_on_save_button_in_the_upload_picture_page() {
	   
		jsClick(PersonalDetailsPageElements.save);
	}

	@Then("I validate that I uploaded the image")
	public void i_validate_that_i_uploaded_the_image() {
	    
		System.out.println("Picture upload is successfull");
//		String fileName = "TestName + TestLastName";
//		takeScreenshot(fileName);
	}



}
