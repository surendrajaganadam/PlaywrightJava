package utils;

import org.testng.annotations.DataProvider;

public class TestDataProviders {

    @DataProvider(name="loginCredentails")
    public static Object[][] getLoginData() {
        return new Object[][] {
                {"demo_user","demo_pass"}
        };
    }
}
