package rahulshettyacademy.tests;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import rahulshettyacademy.TestComponents.BaseTest;
import rahulshettyacademy.projectobjects.*;

public class SubmitOrderTest extends BaseTest {

    @Test(dataProvider = "getData")
    public void submitOrder(HashMap<String, String> input) throws Exception {

        // Login
        ProductCatalogue productCatalogue =
                landingPage.loginApplication(
                        input.get("email"),
                        input.get("password"));

        // Add product
        productCatalogue.addProductToCart(input.get("product"));

        // Go to cart
        CartPage cartPage = productCatalogue.goToCartPage();

        // Validate product
        Assert.assertTrue(
                cartPage.VerifyProductDisplay(input.get("product")),
                "Product not found in cart"
        );

        // Checkout
        CheckoutPage checkoutPage = cartPage.goToCheckout();
        checkoutPage.selectCountry("india");

        // Submit order
        ConfirmationPage confirmationPage =
                checkoutPage.submitOrder();

        // Verify confirmation
        String confirmMessage =
                confirmationPage.verifyConfirmationMessage();

        Assert.assertTrue(
                confirmMessage.contains("Thankyou"),
                "Order confirmation failed"
        );
    }

    @DataProvider
    public Object[][] getData() throws IOException {

        String path = System.getProperty("user.dir")
                + "//src//main//java//rahulshettyacademy//data//PurchaseOrder.json";
        
        

        List<HashMap<String, String>> data =
                getJsonDataToMap(path);

        // Convert List to Object[][]
        return data.stream()
                .map(m -> new Object[]{m})
                .toArray(Object[][]::new);
    }
    
    public List<HashMap<String, String>> getJsonDataToMap(String filePath)
            throws IOException {

        File file = new File(filePath);

        // Check if file exists
        if (!file.exists()) {
            throw new IOException("JSON file not found at path: " + filePath);
        }

        ObjectMapper mapper = new ObjectMapper();

        return mapper.readValue(
                file,
                new TypeReference<List<HashMap<String, String>>>() {}
        );
}
    
}