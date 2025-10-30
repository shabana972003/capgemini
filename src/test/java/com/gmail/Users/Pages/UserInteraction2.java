package com.gmail.Users.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.aventstack.extentreports.ExtentTest;
public class UserInteraction2 {
			private WebDriver driver;
			private ExtentTest test;
//			Base base;
			public UserInteraction2(WebDriver driver,ExtentTest test) {
				this.driver=driver;
				this.test=test;
			}
//		public void setup() {
//
//			driver = new ChromeDriver();
//
//			driver.get("https://demo.guru99.com/test/newtours/");
//
//		}
//
//		public WebDriver getdriver() {
//
//			return driver;
//
//		}

//			@Findby(id = "nameState")
//			private WebElement username;
//			
//			@Findby(id = "State")
//			private WebElement password;
//			
//			@Findby(id = "Gender_0")
//			private WebElement submit;
			
		public void getUsername(String u) {

			WebElement unm = driver.findElement(By.name("userName"));

			unm.sendKeys(u);

		}

		public void getPassword(String pwd) {

			WebElement paswd = driver.findElement(By.name("password"));

			paswd.sendKeys(pwd);

		}

		public void getSubmitButton() {

			WebElement submit = driver.findElement(By.name("submit"));

			submit.click();

		}

	}

	 


