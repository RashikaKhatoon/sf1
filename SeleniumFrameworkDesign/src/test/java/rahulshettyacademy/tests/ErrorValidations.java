package rahulshettyacademy.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.TestComponents.Retry;
import rahulshettyacademy.projectobjects.*;

public class ErrorValidations extends BaseTest {

    @Test(retryAnalyzer = Retry.class)
    public void LoginErrorValidation() throws InterruptedException {

        landingPage.loginApplication(
                "rashika2001khatoon@gmail.com",
                "wrongpassword");

        Assert.assertEquals(
                landingPage.getErrorMessage(),
                "Incorrect email or password.");
    }

    @Test
    public void ProductErrorValidation() throws InterruptedException {

        String productName = "ZARA COAT 3";

        ProductCatalogue productCatalogue =
                landingPage.loginApplication(
                        "rashika2001khatoon@gmail.com",
                        "Rashika@2001");

        productCatalogue.addProductToCart(productName);

        CartPage cartPage = productCatalogue.goToCartPage();

        Boolean match = cartPage.VerifyProductDisplay("ZARA COAT 33");

        Assert.assertFalse(match);
    }
}