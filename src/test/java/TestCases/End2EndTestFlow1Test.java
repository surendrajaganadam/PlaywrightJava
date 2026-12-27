package TestCases;

import PageObjects.*;
import org.testng.annotations.Test;
import utils.JsonUtils;
import utils.TestDataProviders;

import java.io.IOException;
import java.util.Map;

public class End2EndTestFlow1Test extends BaseClass {

    @Test(dataProvider = "loginCredentails", dataProviderClass = TestDataProviders.class, groups = {"regression"})
    public void E2EScenario1(String username, String password) throws InterruptedException, IOException {

        LoginPage loginPageInstance = new LoginPage(page);

        loginPageInstance.navigateToApplication();
        loginPageInstance.loginToApplication(username, password);

        HomePage homePageInstance = new HomePage(page);
        homePageInstance.addProductToCart();

        YourCartPage yourCartPageInstance = new YourCartPage(page);
        yourCartPageInstance.checkOutOperation();

        CheckoutInfoPage checkoutInfoPageInstance = new CheckoutInfoPage(page);
        checkoutInfoPageInstance.selectAddress();

        Object[][] allData = JsonUtils.getJsonData("src/test/resources/testData/paymentData.json");
        Map<String, Object> paymentData = (Map<String, Object>) allData[0][0];

        String cardNumber = paymentData.get("cardnumber").toString();
        String expiryDateNumber = paymentData.get("expirydate").toString();
        String cvvNumber = paymentData.get("cvvnumber").toString();
        String couponNumber = paymentData.get("couponcode").toString();

        PaymentPage paymentPageInstance = new PaymentPage(page);
        paymentPageInstance.processPayment(cardNumber, expiryDateNumber, cvvNumber, couponNumber);

        CheckoutOvevirewPage checkoutOvevirewPageInstance = new CheckoutOvevirewPage(page);
        checkoutOvevirewPageInstance.placeOrder();

        Thread.sleep(3500);
        homePageInstance.logoutFromApplication();



    }

    @Test(dataProvider = "loginCredentails", dataProviderClass = TestDataProviders.class, groups = {"smoke", "regression"})
    public void E2EScenario2(String username, String password) throws InterruptedException, IOException {

        LoginPage loginPageInstance = new LoginPage(page);

        loginPageInstance.navigateToApplication();
        loginPageInstance.loginToApplication(username, password);
        Thread.sleep(3500);
        HomePage homePageInstance = new HomePage(page);
        homePageInstance.logoutFromApplication();



    }
}


