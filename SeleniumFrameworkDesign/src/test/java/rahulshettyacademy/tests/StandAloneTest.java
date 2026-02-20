package rahulshettyacademy.tests;

import java.io.IOException;
import java.time.Duration;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;
import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.projectobjects.CartPage;
import rahulshettyacademy.projectobjects.CheckoutPage;
import rahulshettyacademy.projectobjects.ConfirmationPage;
import rahulshettyacademy.projectobjects.LandingPage;
import rahulshettyacademy.projectobjects.ProductCatalogue;

public class StandAloneTest extends BaseTest{

	@Test
	public void submitOrder() throws IOException, InterruptedException
	{
		


	       driver.quit();
	}
	
}
