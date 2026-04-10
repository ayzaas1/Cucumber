package com.qa.sauceDemo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.Driver;

import static utils.Driver.driver;

public class LoginPage {

//    WebDriver driver = Driver.getDriver("chrome");
    //can use both in parameters of constructor or here bc it is in utils, so it's gonna use the same

    public LoginPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "user-name")
    public WebElement username;

    @FindBy(id = "password")
    public WebElement password;

    @FindBy(id = "login-button")
    public WebElement loginBtn;


    @FindBy(tagName = "h3")
    public WebElement lockedOutMessage;

}
