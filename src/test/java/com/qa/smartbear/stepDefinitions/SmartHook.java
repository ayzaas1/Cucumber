package com.qa.smartbear.stepDefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.WebDriver;
import utils.BrowserUtils;
import utils.ConfigReader;
import utils.Driver;

public class SmartHook {

    public WebDriver driver;

    @Before
    public void setup() {
        driver = Driver.getDriver("chrome");
        driver.get(ConfigReader.readProperty("smart_url"));
    }


    @After
    public void tearDown(Scenario scenario) {
        BrowserUtils.getScreenShotCucumber(driver, scenario);
//        Driver.closeDriver();
    }
}




