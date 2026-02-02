package com.neotech.pages;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.neotech.testbase.BaseClass;

public class DashboardPageElements {

	@FindBy(id = "ohrm-small-logo")
	public WebElement logo;

	@FindBy(id = "account-name")
	public WebElement accountName;

	@FindBy(xpath = "//span[text()='PIM']")
	public WebElement PIM;

	@FindBy(xpath = "//span[text()='Add Employee']")
	public WebElement addEmp;

//	@FindBy(linkText="Add Employee")
//	public WebElement addEmployeeLink;

	@FindBy(xpath = "//h5[text()='Add Employee']")
	public WebElement addEmpModalPopUp;

	@FindBy(xpath = "//span[text()='Employee List']")
	public WebElement employeeList;

	@FindBy(id = "account-job")
	public WebElement accountMenu;

	@FindBy(id = "logoutLink")
	public WebElement logout;

	@FindBy(xpath = "//li[@id='menu_news_More']/a")
	public WebElement moreMenuItem;

	@FindBy(xpath = "//div[@id='menu-content']/ul/li")
	public List<WebElement> menuList;

	public DashboardPageElements() {

		PageFactory.initElements(BaseClass.driver, this);

	}
}
