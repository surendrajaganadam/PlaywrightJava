package TestCases;

import PageObjects.LoginPage;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class LoginPageTest {

    public static void main() {

        Playwright playwright = Playwright.create(); //playwright engine
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false)); //browser launch
        Page page = browser.newPage();

        LoginPage loginPageInstance = new LoginPage(page);

        loginPageInstance.navigateToApplication();
        loginPageInstance.loginToApplication("demo_user","demo_pass");

    }
}
