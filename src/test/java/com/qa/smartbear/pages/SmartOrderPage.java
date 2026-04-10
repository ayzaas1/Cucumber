package com.qa.smartbear.pages;

import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.BrowserUtils;

public class SmartOrderPage {
    public SmartOrderPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }


    @FindBy(css = "#ctl00_MainContent_fmwOrder_ddlProduct")
    WebElement productBox;

    @FindBy(css = "#ctl00_MainContent_fmwOrder_txtQuantity")
    WebElement quantity;

    @FindBy(css = "#ctl00_MainContent_fmwOrder_txtName")
    WebElement customerName;

    @FindBy(css = "#ctl00_MainContent_fmwOrder_TextBox2")
    WebElement street;

    @FindBy(css = "#ctl00_MainContent_fmwOrder_TextBox3")
    WebElement city;

    @FindBy(css = "#ctl00_MainContent_fmwOrder_TextBox4")
    WebElement state;

    @FindBy(css = "#ctl00_MainContent_fmwOrder_TextBox5")
    WebElement zipCode;


    @FindBy(css = "#ctl00_MainContent_fmwOrder_cardList_0")
    WebElement cardVisa;
    @FindBy(css = "#ctl00_MainContent_fmwOrder_cardList_1")
    WebElement cardMasterCard;
    @FindBy(css = "#ctl00_MainContent_fmwOrder_cardList_2")
    WebElement cardAmericanExpress;


    @FindBy(css = "#ctl00_MainContent_fmwOrder_TextBox6")
    WebElement cardNumber;

    @FindBy(css = "#ctl00_MainContent_fmwOrder_TextBox1")
    WebElement expireDate;

    @FindBy(css = "#ctl00_MainContent_fmwOrder_InsertButton")
    WebElement processButton;

    @FindBy(tagName = "strong")
    WebElement message;

    public void provideProductInformation(String productName, String quantity) {
        BrowserUtils.selectBy(productBox, productName, "text");
        this.quantity.clear();
        this.quantity.sendKeys(quantity);
    }

    public void provideAddressInformation(String customerName, String street, String city, String state, String zipCode) {
        this.customerName.sendKeys(customerName);
        this.street.sendKeys(street);
        this.city.sendKeys(city);
        this.state.sendKeys(state);
        this.zipCode.sendKeys(zipCode);
    }


    public void providePaymentInformation(String cardType, String cardNumber, String expireDate) {
        cardType = cardType.toLowerCase();
        switch (cardType) {
            case "visa":
                cardVisa.click();
                break;
            case "mastercard":
                cardMasterCard.click();
                break;
            case "american express":
                cardAmericanExpress.click();
                break;
            default:
                Assert.fail("Please provide visa, mastercard or american express");
        }
        this.cardNumber.sendKeys(cardNumber);
        this.expireDate.sendKeys(expireDate);
    }


    public void clickProcessButtonAndValidateMessage(String expectedMessage) {
        processButton.click();
        Assert.assertEquals(expectedMessage, message.getText());
    }

}
