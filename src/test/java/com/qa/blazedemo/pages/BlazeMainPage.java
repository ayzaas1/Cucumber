package com.qa.blazedemo.pages;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.BrowserUtils;

import java.util.List;

public class BlazeMainPage {
    public BlazeMainPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//select[@name='fromPort']")
    WebElement departureBox;

    @FindBy(xpath = "//select[@name='toPort']")
    WebElement destinationBox;

    @FindBy(xpath = "//input[@type='submit']")
    WebElement findFlightButton;


    @FindBy(tagName = "h3")
    WebElement header;


    @FindBy(xpath = "//input[@type='submit']")
    List<WebElement> allFlights;

    @FindBy(css = "#inputName")
    WebElement name;

    @FindBy(css = "#address")
    WebElement address;

    @FindBy(css = "#city")
    WebElement city;

    @FindBy(css = "#state")
    WebElement state;

    @FindBy(css = "#zipCode")
    WebElement zipCode;

    @FindBy(css = "#cardType")
    WebElement cardType;

    @FindBy(css = "#creditCardNumber")
    WebElement creditCardNumber;

    @FindBy(css = "#creditCardMonth")
    WebElement month;

    @FindBy(css = "#creditCardYear")
    WebElement year;

    @FindBy(css = "#nameOnCard")
    WebElement nameOnTheCard;

    @FindBy(css = "#rememberMe")
    WebElement rememberMeBox;

    @FindBy(xpath = "//input[@type='submit']")
    WebElement purchaseFlightButton;

    @FindBy(xpath = "//h1")
    WebElement message;


    public void chooseDeparture(String city) {
        BrowserUtils.selectBy(departureBox, city, "text");
    }

    //FOr every-step I create a method
    public void chooseDestinationAndClickFindButton(String destinationCity) {
        BrowserUtils.selectBy(destinationBox, destinationCity, "text");
        findFlightButton.click();
    }

    public void validateHeader(String expectedHeader) {
        Assert.assertEquals(expectedHeader, header.getText());
    }


    public void chooseFlight() {
        //get(0) means, get the first option
        allFlights.get(0).click();
    }

    public void providePersonalInformation(String name, String address, String city, String state, String zipCode) {
        this.name.sendKeys(name);
        this.address.sendKeys(address);
        this.city.sendKeys(city);
        this.state.sendKeys(state);
        this.zipCode.sendKeys(zipCode);
    }

    public void provideCardInformation(String cardType, String cardNumber, String cardMonth, String cardYear,
                                       String nameOnCard) {

        BrowserUtils.selectBy(this.cardType, cardType, "text");
        this.creditCardNumber.sendKeys(cardNumber);
        this.month.sendKeys(cardMonth);
        this.year.sendKeys(cardYear);
        this.nameOnTheCard.sendKeys(nameOnCard);
    }

    public void rememberMeButtonPurchaseFlight() {
        Assert.assertTrue(rememberMeBox.isDisplayed() && rememberMeBox.isEnabled() && !rememberMeBox.isSelected());
        rememberMeBox.click();
        purchaseFlightButton.click();
    }

    public void validateMessage(String expectedMessage) {
        Assert.assertEquals(expectedMessage, message.getText());
    }
}
