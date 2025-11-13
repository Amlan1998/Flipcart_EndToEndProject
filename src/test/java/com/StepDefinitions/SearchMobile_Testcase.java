package com.StepDefinitions;

import java.io.IOException;

import com.BaseClass.Library;
import com.Pages.SearchPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SearchMobile_Testcase extends Library {

	SearchPage sp;

	@Given("Launch the Flipkart application")
	public void launch_the_flipkart_application() throws IOException {

		launchApplication();

	}

	@When("Close the popup")
	public void close_the_popup() {
		sp = new SearchPage(driver);
		sp.popup();

	}

	@Then("It should navigate to the Home page")
	public void it_should_navigate_to_the_home_page() {

		sp = new SearchPage(driver);
		sp.homescreen();
	}

	@Given("User enters the Text in the Search field")
	public void user_enters_the_text_in_the_search_field() {
		sp = new SearchPage(driver);
		sp.search("Mobile");

	}

	@When("Click the search button")
	public void click_the_search_button() {
		sp = new SearchPage(driver);
		sp.clickSearch();

	}

	@Then("It should navigate to the search result page and display the relevant details")
	public void it_should_navigate_to_the_search_result_page_and_display_the_relevant_details() {
		sp = new SearchPage(driver);
		sp.result();

	}

	@Then("Extract the results and print in console")
	public void extract_the_results_and_print_in_console() {
		sp = new SearchPage(driver);
		sp.getEntireResult();

	}

	@Then("Print the third result and keep it in the console")
	public void print_the_third_result_and_keep_it_in_the_console() {
		sp = new SearchPage(driver);
		sp.printThirdResult();

	}

}
