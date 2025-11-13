package com.StepDefinitions;



import com.BaseClass.Library;
import com.Pages.Filters_Page;
import com.ReuseableFunctions.SeleniumReusable;

import io.cucumber.java.en.Then;

public class Filter_StepDefinitions extends Library {
	Filters_Page fp;
	SeleniumReusable sr;
	

	@Then("Select Minimum and Maximum amount")
	public void select_minimum_and_maximum_amount() {
		sr=new SeleniumReusable(driver);
		fp = new Filters_Page(driver);
		fp.minDropdown();
		fp.maxDropdown();
	}

	@Then("Select the Brand")
	public void select_the_brand()  {
		fp = new Filters_Page(driver);
		fp.brand();

	}

	@Then("Select the Ram")
	public void select_the_ram() {
		fp = new Filters_Page(driver);
		fp.ram();

	}

	@Then("Select the Battery Capacity")
	public void select_the_battery_capacity() {
		fp = new Filters_Page(driver);
		fp.battery();
		fp.batteryCapacity();

	}

	@Then("It should display the relevant results")
	public void it_should_display_the_relevant_results() {

		fp = new Filters_Page(driver);
		fp.afterSearchFilter();

	}

}
