package com.users.runner;

import org.junit.runner.RunWith;
 
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
 
@RunWith(Cucumber.class)
@CucumberOptions(
		features=".\\src\\test\\java\\Com\\Gmail\\Users\\Features\\Scenario.feature",
		glue="Com.Gmail.Users.StepDef"
		)
 
public class ScenarioRunner {

}
