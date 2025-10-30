package com.users.runner;
import org.junit.runner.RunWith;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
 
@RunWith(Cucumber.class)
@CucumberOptions(
		features=".\\src\\test\\java\\com\\gmail\\Users\\Features\\Datatablefeature.feature",
		glue="com.gmail.Users.stepdef",
		//tags=("@TC1 or @TC2")
		tags="@TC3",
		plugin = {"pretty", "html:Reports/cucumber-reports.html"}
	)
 
public class DtRunner {

}
