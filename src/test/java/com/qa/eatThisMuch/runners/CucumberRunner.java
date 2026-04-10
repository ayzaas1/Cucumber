package com.qa.eatThisMuch.runners;


//used to configure our cucumber
//when we add RunWith - it's gonna have junit + cucumber
//CucumberOptions to add plugin, features, glue, tags
//plugins to provide reports
//json is like html another text file
//tag is used ro run specific scenario

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        plugin = {"html:target/cucumberReport.html", "json:target/testReport.json"},
        features = "src/test/resources/eatThisMuch",
        glue = "com/qa/eatThisMuch/stepDefs",
        tags = "@googleHistory3",
        dryRun = false
)
public class CucumberRunner {
}
