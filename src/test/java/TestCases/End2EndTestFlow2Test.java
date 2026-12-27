package TestCases;

import PageObjects.*;
import org.testng.annotations.Test;
import utils.TestDataProviders;

import java.io.IOException;

public class End2EndTestFlow2Test extends BaseClass {

    @Test(dataProvider = "loginCredentails", dataProviderClass = TestDataProviders.class, groups = {"regression"})
    public void E2EScenario3(String username, String password) throws InterruptedException, IOException {

        LoginPage loginPageInstance = new LoginPage(page);

        loginPageInstance.navigateToApplication();
        loginPageInstance.loginToApplication(username, password);





    }


}


