package com.neotech.pages;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.neotech.testbase.BaseClass;



public class WebRestaurantPage {

	
	@FindBy(xpath="//div[@class='hidden flex-1 ml-0 lt:flex max-w-[900px]']//input[@id='searchval']")
	public WebElement searchBox;
	
	@FindBy(xpath="//button[@value='Search']")
	public WebElement searchBtn;
	// //div[@class='flex flex-nowrap h-10 w-full']/button/span[@class='sr-only']
	
	@FindBy(xpath="//div[@id='paging']/nav/ul")
	public List <WebElement> pages;

	@FindBy(xpath="//div[@id='paging']//li[8]")
	public WebElement clickBtn;
	
	@FindBy(xpath="//div[@data-item-number='109ttf306']")
	public WebElement addToChart;
	
	//div[60]//input[@name='addToCartButton']
	
	@FindBy(xpath="//a[@data-testid='cart-button']")
	public WebElement goToChart;
	
	@FindBy(xpath="//button[text()='Empty Cart']")
	public WebElement emptyChart;
	
	public WebRestaurantPage() {
		
		PageFactory.initElements(BaseClass.driver, this);
	}
}
