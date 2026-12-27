package TestCases;

import PageObjects.*;
import org.testng.annotations.Test;
import utils.JsonUtils;
import utils.TestDataProviders;

import java.io.IOException;
import java.util.Map;

public class End2EndTestFlow3Test extends BaseClass {

    @Test(dataProvider = "loginCredentails", dataProviderClass = TestDataProviders.class, groups = {"smoke", "regression"})
    public void E2EScenario4(String username, String password) throws InterruptedException, IOException {

        LoginPage loginPageInstance = new LoginPage(page);

        loginPageInstance.navigateToApplication();
        loginPageInstance.loginToApplication(username, password);

        HomePage homePageInstance = new HomePage(page);
        homePageInstance.addProductToCart();

        YourCartPage yourCartPageInstance = new YourCartPage(page);
        yourCartPageInstance.checkOutOperation();





    }


}


