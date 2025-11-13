Feature: To validate the Flipkart Application

Background: 

Given Launch the Flipkart application
When Close the popup
Then It should navigate to the Home page

Scenario: To validate the Search Functionality

Given User enters the Text in the Search field
When Click the search button
Then It should navigate to the search result page and display the relevant details
Then Extract the results and print in console
Then Print the third result and keep it in the console
And Select Minimum and Maximum amount
And Select the Brand
And Select the Ram
And Select the Battery Capacity
Then It should display the relevant results