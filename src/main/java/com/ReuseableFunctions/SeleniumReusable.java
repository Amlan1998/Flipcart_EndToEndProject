package com.ReuseableFunctions;

import java.io.File;
import java.time.Duration;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.BaseClass.Library;

public class SeleniumReusable extends Library {

	WebDriverWait wait;
	JavascriptExecutor js;

	public SeleniumReusable(WebDriver driver) {

		Library.driver = driver;

		wait = new WebDriverWait(driver, Duration.ofSeconds(15));

	}

	public void enterValue(WebElement element, String text) {

		try {
			waitForVisibility(element);
			// waitForClickable(element);
			element.sendKeys(text);
			textPresentInElement(element, text);
		} catch (NoSuchElementException e) {

			System.out.println("Element not visible" + element);
			System.out.println("*********************************");
			// stackTrace(e);
		} catch (Exception e) {
			System.out.println("Target text not present");
			System.out.println("*********************************");
		}
	}

	public void click(WebElement element) {
		try {
			waitForVisibility(element);

			waitForClickable(element);
			element.click();
			waitForSelection(element);

		} catch (NoSuchElementException e) {

			System.out.println("Element not visible" + element);
			System.out.println("*********************************");
			// stackTrace(e);
		}

		catch (Exception e) {
			// stackTrace(e);
			System.out.println("Element not clickable" + element);

			System.out.println("*********************************");
		}
	}

	public void clickjs(WebElement element) {
		try {
			waitForVisibility(element);
			js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].click", element);
		} catch (Exception e) {
			System.out.println("No such Element Exception " + element);

		}

	}

	public void getTitle() {
		try {

			System.out.println(driver.getTitle());
		} catch (Exception e) {
			System.out.println("Couldn't get title");
		}

	}

	public void screenshot(String path) {
		TakesScreenshot TS = (TakesScreenshot) driver;
		File source = TS.getScreenshotAs(OutputType.FILE);

		try {
			FileUtils.copyFile(source, new File(path));
		} catch (Exception e) {

			System.out.println("Screenshot not found");
		}
	}

	public void getAllListTexts(List<WebElement> element) {
		List<WebElement> text = element;
		System.out.println(element.size());

		for (WebElement textCount : text) {
			System.out.println("*********************************************");
			System.out.println(textCount.getText());
			System.out.println("*********************************************");

		}
	}

	public void getTargetText(WebElement element) {

		waitForVisibility(element);
		System.out.println(element.getText());
	}

	public void dropdown(WebElement element, String text) {
		Select drp = new Select(element);
		try {
			waitForVisibility(element);
			waitForClickable(element);
			System.out.println(element.isDisplayed());
			System.out.println(element.isEnabled());

			drp.selectByVisibleText(text);

			waitForSelection(element);

		} catch (NoSuchElementException e) {

			System.out.println("Element not visible" + element);
			System.out.println("*********************************");
			// stackTrace(e);
		}

		try {

		} catch (Exception e) {
			System.out.println("Unable to select Element" + element);
		}

		try {
			textPresentInElement(element, text);
		} catch (Exception e) {
			System.out.println("Target text not present in Element");
		}

	}

	public void scrollDown(WebElement element) {

		waitForVisibility(element);
		js = (JavascriptExecutor) driver;

		js.executeScript("arguments[0].scrollIntoView();", element);

	}

// All Wait helper methods: -------------------------------------------------------

	public void waitForVisibility(WebElement element) {
		try {
			wait.until(ExpectedConditions.visibilityOf(element));
		} catch (Exception e) {
			System.out.println("Element not visible: " + element);
		}
	}

	public void waitForClickable(WebElement element) {
		try {
			wait.until(ExpectedConditions.elementToBeClickable(element));
		} catch (Exception e) {
			System.out.println("Element not clickable: " + element);
		}
	}

	public void waitForPresence(String xpath) {
		try {
			wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(xpath)));
		} catch (Exception e) {
			System.out.println("Element not present for locator: " + xpath);
		}
	}

	public void waitForSelection(WebElement element) {
		try {
			wait.until(ExpectedConditions.elementToBeSelected(element));
		} catch (Exception e) {
			System.out.println("Element not selected");
		}

	}

	public void textPresentInElement(WebElement element, String text) {
		try {
			System.out.println(wait.until(ExpectedConditions.textToBePresentInElement(element, text)));

		} catch (Exception e) {
			System.out.println("Incorrect Text");

		}

	}

	public void stackTrace(Exception e) {
		try {
			e.printStackTrace();
			System.out.println("******************************");
		}

		catch (Exception r) {
			System.out.println("Unexpected");
		}
	}

}
