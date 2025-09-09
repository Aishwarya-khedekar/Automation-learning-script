package com.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
@CucumberOptions(
		features = "Cucumber",//featureFile name
		glue = "Cucumber",//Step definition(code)
		tags="@login",
		//dryRun=true,
		plugin = "html:./CucumberReport\\report.html"
		)

public class CucumberRunner extends AbstractTestNGCucumberTests{

}

