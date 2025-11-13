package com.Pages;

import java.util.List;
import java.util.NoSuchElementException;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.BaseClass.Library;
import com.ReuseableFunctions.SeleniumReusable;

public class SearchPage extends Library {

	SeleniumReusable sr;

	public SearchPage(WebDriver driver) {
		Library.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(name = "q")
	WebElement searchText;

	@FindBy(xpath = "//html[@class = 'useInterFont en-fonts-loaded']")
	WebElement homepage;

	@FindBy(xpath = "//html[@lang='en']")
	WebElement searchResult;

	@FindBy(xpath = "/html/body/div[4]/div/span")
	WebElement popup;

	@FindBy(xpath = "//*[@class='_75nlfW']")
	List<WebElement> mobileList;

	@FindBy(xpath = "//*[@id=\"container\"]/div/div[3]/div[1]/div[2]/div[4]/div/div/div/a/div[2]")
	WebElement thirdItem;

	



	public void popup() {
		try {
			sr = new SeleniumReusable(driver);
			sr.click(popup);
		} catch (NoSuchElementException e) {
			System.out.println("Element not found");
		}
	}

	public void search(String text) {

		sr = new SeleniumReusable(driver);
		sr.enterValue(searchText, text);

	}

	public void clickSearch() {
		searchText.sendKeys(Keys.ENTER);
	}

	public void homescreen() {
		System.out.println(homepage.isDisplayed());
	}

	public void result() {
		searchResult.isDisplayed();
		driver.getTitle();

	}

	public void getEntireResult() {

		sr = new SeleniumReusable(driver);
		sr.getAllListTexts(mobileList);

	}

	public void printThirdResult() {

		sr = new SeleniumReusable(driver);
		sr.getTargetText(thirdItem);

	}

}
