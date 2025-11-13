package com.Pages;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.BaseClass.Library;
import com.ReuseableFunctions.SeleniumReusable;

public class Filters_Page extends Library {

	SeleniumReusable sr;
	WebDriverWait wait;
	

	public Filters_Page(WebDriver driver) {
		Library.driver = driver;
		PageFactory.initElements(driver, this);

	}
	
	

	@FindBy(xpath = "//*[@class='suthUA']/select")
	WebElement minAmountDropdown;

	@FindBy(xpath = "//*[@class='tKgS7w']/select")
	WebElement maxAmountDropdown;

	@FindBy(xpath = "//div[contains(text(),'3 GB')]/preceding-sibling::div")
	WebElement ram;

	@FindBy(xpath = "//div[text()='Battery Capacity']")
	WebElement batteryDropdown;

	@FindBy(xpath = "//div[text()='5000 - 5999 mAh']/preceding-sibling::div")
	WebElement batteryCapacity;

	@FindBy(xpath = "//*[contains(text(),'MOTOROLA')]/preceding-sibling::div")
	WebElement brand;
	
	@FindBy (xpath = "//*[@id=\"container\"]/div/div[3]/div[1]/div[2]/div[2]/div/div/div/a/div[2]")
	WebElement beforeSearch;
	
	@FindBy (xpath = "//*[@id=\"container\"]/div/div[3]/div/div[2]/div[2]/div/div/div/a/div[2]")
	WebElement afterSearch;

	public void minDropdown() 
	{
		sr = new SeleniumReusable(driver);
		// sr.scrollDown(minAmountDropdown);
		//try {
			sr.dropdown(minAmountDropdown, "₹10000");
		//} catch (Exception e) {
		//	e.printStackTrace();
		//}

	}

	public void maxDropdown() 
	{
		sr = new SeleniumReusable(driver);
		sr.dropdown(maxAmountDropdown, "₹20000");

	}

	public void brand() 
	{
		sr = new SeleniumReusable(driver);
		sr.click(brand);
	}

	public void ram() 
	{
		sr = new SeleniumReusable(driver);
		sr.click(ram);
	}

	public void battery() 
	{
		sr = new SeleniumReusable(driver);
		sr.click(batteryDropdown);
		
	}

	public void batteryCapacity() 
	{
		sr = new SeleniumReusable(driver);
		sr.click(batteryCapacity);
	}
	
	public void beforeSearchFilter() 
	{
		
		System.out.println(beforeSearch.getText());
	
	}
	
	public void afterSearchFilter() 
	{
		
		System.out.println(afterSearch.getText());
	}

}