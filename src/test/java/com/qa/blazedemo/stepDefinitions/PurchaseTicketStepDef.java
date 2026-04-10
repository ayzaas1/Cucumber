package com.qa.blazedemo.stepDefinitions;

import com.qa.blazedemo.pages.BlazeMainPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import utils.Driver;

public class PurchaseTicketStepDef {

    WebDriver driver = Driver.getDriver("chrome");
    BlazeMainPage blazeMainPage = new BlazeMainPage(driver);


    @Given("User navigates to the {string}")
    public void user_navigates_to_the(String url) {
        driver.navigate().to(url);
    }

    @When("User chooses {string} for departure")
    public void user_chooses_for_departure(String departureCity) {
        blazeMainPage.chooseDeparture(departureCity);
    }

    @When("User chooses {string} for destination and click find-flights button")
    public void user_chooses_for_destination_and_click_find_flights_button(String destinationCity) {
        blazeMainPage.chooseDestinationAndClickFindButton(destinationCity);
    }

    @Then("User validates {string} header from the next page")
    public void user_validates_header_from_the_next_page(String expectedMessage) {
        blazeMainPage.validateHeader(expectedMessage);
    }

    @When("User chooses the first flight")
    public void user_chooses_the_first_flight() {
        blazeMainPage.chooseFlight();
    }

    @When("User provides {string},{string},{string},{string},{string} to information section")
    public void user_provides_to_information_section(String name, String address, String city, String state, String zipCode) {
        blazeMainPage.providePersonalInformation(name, address, city, state, zipCode);
    }

    @When("User provides {string},{string},{string},{string},{string} to card Information section")
    public void user_provides_to_card_information_section(String cardType, String cardNumber, String cardMonth, String cardYear,
                                                          String nameOnCard) {
        blazeMainPage.provideCardInformation(cardType, cardNumber, cardMonth, cardYear, nameOnCard);

    }

    @When("User clicks remember me Button and purchase flight button")
    public void user_clicks_remember_me_button_and_purchase_flight_button() {
        blazeMainPage.rememberMeButtonPurchaseFlight();
    }

    @Then("User validates {string} from next page")
    public void user_validates_from_next_page(String expectedMessage) {
        blazeMainPage.validateMessage(expectedMessage);
    }


}
