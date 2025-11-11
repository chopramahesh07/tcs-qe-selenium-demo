package test;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Test;


public class LoginPageTest extends BaseTest {
	
	@Test
	
	public void titleValidation() {
		String expectedResult = "Facebook – log in or sign up";
		String actualResult = driver.getTitle();
		
		Reporter.log("Expected Result: " + expectedResult);
		Reporter.log("Actual Result: " + actualResult);
		
		assertTrue(expectedResult.equals(actualResult), "Page title validation failed!");
	}

	@Test
	public void WelcomeMessageValidation() {
		String expectedResult = "Facebook helps you connect and share with the people in your life.";
		String actualResult = driver.findElement(By.xpath("//h2[@class='_8eso']")).getText();
		
		Reporter.log("Expected Result: " + expectedResult);
		Reporter.log("Actual Result: " + actualResult);
		
		assertTrue(expectedResult.equals(actualResult), "Welcome Message validation failed!");
	}
	
	@Test
	public void InboxPlaceholderValidation() {
		String expectedResult = "Email address or phone number";
		String actualResult = driver.findElement(By.id("email")).getAttribute("placeholder");
		
		Reporter.log("Expected Result: " + expectedResult);
		Reporter.log("Actual Result: " + actualResult);
		
		assertTrue(expectedResult.equals(actualResult), "Inbox Placeholder validation failed!");
	}
	
	@Test
	public void PasswordPlaceholderValidation() {
		String expectedResult = "Password";
		String actualResult = driver.findElement(By.id("pass")).getAttribute("placeholder");
		
		Reporter.log("Expected Result: " + expectedResult);
		Reporter.log("Actual Result: " + actualResult);
		
		assertTrue(expectedResult.equals(actualResult), "Password Placeholder validation failed!");
	}
	
}
