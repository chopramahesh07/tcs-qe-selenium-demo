package test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;

public class BaseTest {
	
	String browser = "chrome";
	String baseUrl = "https://www.facebook.com/";
	public static WebDriver driver;
	
	@BeforeTest
	public void setup() {
		//open the browser
		driver = new ChromeDriver();
		
		//open the application url
		driver.get(baseUrl);
		
	}
	
	@AfterTest
	public void teardown() {
		
		//close the browser
		driver.quit();
	}

}
