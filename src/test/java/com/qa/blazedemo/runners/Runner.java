package com.qa.blazedemo.runners;


import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;


//RunWith is a special annotation that run your feature file with Cucumber
//It comes from Junit
//Junit is supporting tool

@RunWith(Cucumber.class)
//CucumberOptions is also special annotation from jUnit that  has some keyword to support automation
@CucumberOptions(

        features = "src/test/resources/blazedemo",//location of features files (CONTENT ROOT), we provide Content Root in double quotes "content root=> file where features, COPY PATH=> right click and choose "
        glue = "com/qa/blazedemo/stepDefinitions", //location of step definitions (SOURCE ROOT)
        dryRun = false, //it is a way to get snips without executing your steps
        tags = "@regression", //it's a way to filter your test cases
        plugin={"pretty","html:target/uiReport.html","rerun:target/uiFailedTests.txt"} //special keyword to
)


public class Runner {
}
