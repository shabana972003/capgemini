package com.users.runner;

import org.junit.runner.RunWith;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(
		features =".\\src\\test\\java\\com\\gmail\\Users\\Features\\Scenario.feature",
		glue = "com.gmail.Users.stepdef",
		plugin = {"pretty", "html:Reports/cucumber-report.html"}
		)
public class TestRunner2 extends AbstractTestNGCucumberTests {

 
}