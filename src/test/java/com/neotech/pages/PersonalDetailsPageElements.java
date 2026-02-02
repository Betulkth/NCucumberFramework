package com.neotech.pages;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.neotech.testbase.BaseClass;

public class PersonalDetailsPageElements {

	@FindBy(xpath = "//h4[text()='Personal Details']")
	public WebElement personalDetails;

	@FindBy(id = "firstName")
	public WebElement firstName;

	@FindBy(id = "employeeId")
	public WebElement employeeId;

	@FindBy(id = "pim.navbar.employeeName")
	public WebElement fullName;

	//////////////////////////////////////////////////////////////
	@FindBy(xpath = "//img[@class='circle profile-photo valign tooltipped']")
	public WebElement pictureAvatar;

	@FindBy(id = "employeePicture")
	public WebElement photoBtn;

	@FindBy(xpath = "//a[text()='Save']")
	public WebElement save;

	@FindBy(xpath = "//span[text()='Accepts up to 5MB']")
	public WebElement mb;
	///////////////////////////////////////////////////////////////

	@FindBy(xpath = "//div[@class='form-group schema-form-submit right']/button")
	public WebElement firstSaveBtn;

	@FindBy(id = "licenseNo")
	public WebElement driverLicence;

	@FindBy(xpath="//label[text()='Smoker']")
	public WebElement smokerBox;

	@FindBy(id = "emp_gender")
	public WebElement genderDD;

	@FindBy(xpath = "//div[@id='emp_gender_inputfileddiv']//input")
	public WebElement genderInput;

	@FindBy(xpath = "//div[@id='emp_gender_inputfileddiv']//li/span")
	public List<WebElement> genderOptions;

	@FindBy(id = "nation_code")
	public WebElement nationalityBox;

	@FindBy(xpath = "//div[@id='nation_code_inputfileddiv']//li/span")
	public List<WebElement> nationOptions;

	// open the calendar
	@FindBy(xpath = "//input[@id='emp_dri_lice_exp_date']/following-sibling::span[1]//i")
	public WebElement licExpInput;

	// click the year
	@FindBy(xpath = "//div[@class='select-wrapper picker__select--year']//input")
	public WebElement licExpYearInput;

	// list all the years
	@FindBy(xpath = "//div[@class='select-wrapper picker__select--year']//li")
	public List<WebElement> licExpYearOptions;

	// click the month
	@FindBy(xpath = "//div[@class='select-wrapper picker__select--month']//input")
	public WebElement licExpMonthInput;

	// list all the years
	@FindBy(xpath = "//div[@class='select-wrapper picker__select--month']//li")
	public List<WebElement> licExpMonthOptions;

	@FindBy(xpath = "//input[@id='emp_dri_lice_exp_date']/following-sibling::span[1]//table//tr/td")
	public List<WebElement> licExpDays;

	@FindBy(xpath = "//form[@id='pimPersonalDetailsForm']//button[@type='submit']")
	public WebElement detailsSaveBtn;

	public PersonalDetailsPageElements() {
		PageFactory.initElements(BaseClass.driver, this);
	}
}
