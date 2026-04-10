package com.qa.blazedemo.runners;

//run only failed tests


import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;
@RunWith(Cucumber.class)
//CucumberOptions is also special annotation from jUnit that  has some keyword to support automation
@CucumberOptions(

        features = "@target/uiFailedTests.txt",//failed text
        glue = "com/qa/blazedemo/stepDefinitions", //location of step definitions (SOURCE ROOT)
        dryRun = false, //it is a way to get snips without executing your steps
        tags = "@regression", //it's a way to filter your test cases
        plugin={"pretty","html:target/uiReport.html","rerun:target/uiFailedTests.txt"} ///it is a special keyword to be used for getting report card, dont change anything beside uiReport => name we can call it anyways
)
public class ReRunner {
}
