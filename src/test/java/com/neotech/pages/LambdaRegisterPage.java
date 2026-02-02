package com.neotech.pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.neotech.testbase.BaseClass;



public class LambdaRegisterPage {

	// https://accounts.lambdatest.com/register
	
	@FindBy(id="email")
	public WebElement emailBox;
	
	@FindBy(id="userpassword")
	public WebElement passwordBox;
	
	@FindBy(xpath="//button[text()='SIGN UP']")
	public WebElement loginBtn;
	
	public LambdaRegisterPage() {
		
		PageFactory.initElements(BaseClass.driver, this);
	}
	
	
	
	
	
	
	
	
}
