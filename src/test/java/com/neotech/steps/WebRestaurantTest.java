package com.neotech.steps;

import org.openqa.selenium.JavascriptExecutor;

import com.neotech.pages.WebRestaurantPage;
import com.neotech.utils.CommonMethods;


public class WebRestaurantTest extends CommonMethods {


	
//	This is the test case
//    Must be runnable on Windows 10
//    Written in Java or Groovy, using Selenium
//    Chrome browser
//    Use of WebDriverManager highly recommended (We will learn it in 2 weeks)
//    No BDD approach is allowed. (We will learn it in 3 weeks)
	
//   Test case:
//    Go to https://www.webstaurantstore.com/
//    Search for 'stainless work table'.
//    Go to the next page, until the last one.
//    Add the last of found items to the Cart.
//    Empty the Cart.
	
	public static void main(String[] args) {
		
		setUp();
		wait(1);
		
		WebRestaurantPage search = new WebRestaurantPage();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		sendText(search.searchBox, "stainless work table");
		wait(1);
		
		jsClick(search.searchBtn);
		wait(2);
		
		// scroll down
		//js.executeScript("arguments[0].scrollIntoView(true)", search.clickBtn);
		js.executeScript("window.scrollBy(0,7000)");
		wait(4);
		
		// go to the last page
		
		for(int i=1; i < search.pages.size(); i++) {
			wait(2);
			click(search.clickBtn);
			js.executeScript("window.scrollBy(0,7000)");
			break;
		}
		wait(2);
		
//	    Add the last of found items to the Cart.
		click(search.addToChart);
		wait(2);
		
//	    Empty the Cart.
		click(search.goToChart);
		wait(2);
		click(search.emptyChart);
		
		
		
		
		wait(4);
		tearDown();
	}
}
