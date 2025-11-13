package com.BaseClass;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Library {

	public static Properties prop;
	public static WebDriver driver;

	public void launchApplication() throws IOException {
		FileInputStream input = new FileInputStream(
				System.getProperty("user.dir") + "/src/test/resources/Properties/Config.Property");

		prop = new Properties();
		prop.load(input);

		try {
			if (prop.getProperty("browser").equalsIgnoreCase("chrome")) {
				WebDriverManager.chromedriver().setup();
				driver = new ChromeDriver();
				driver.get(prop.getProperty("url"));
			} else if (prop.getProperty("browser").equalsIgnoreCase("firefox")) {
				WebDriverManager.firefoxdriver().setup();
				driver = new FirefoxDriver();
				driver.get(prop.getProperty("url"));
			}
			driver.manage().window().maximize();

		} catch (Exception e) {
			System.out.println("Unable to launch Browser");
		}
		try {
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		} 
		catch(Exception e) {
			e.printStackTrace();
			}
		}

	public void tearDown() {
		driver.close();
	}
}
