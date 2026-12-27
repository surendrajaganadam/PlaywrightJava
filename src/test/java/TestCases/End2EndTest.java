package TestCases;

import PageObjects.*;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class End2EndTest {

    public static void main() throws InterruptedException {

        Playwright playwright = Playwright.create(); //playwright engine
        Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false)); //browser launch
        Page page = browser.newPage();

        LoginPage loginPageInstance = new LoginPage(page);

        loginPageInstance.navigateToApplication();
        loginPageInstance.loginToApplication("demo_user","demo_pass");

        HomePage homePageInstance = new HomePage(page);
        homePageInstance.addProductToCart();

        YourCartPage yourCartPageInstance = new YourCartPage(page);
        yourCartPageInstance.checkOutOperation();

        CheckoutInfoPage checkoutInfoPageInstance = new CheckoutInfoPage(page);
        checkoutInfoPageInstance.selectAddress();

        PaymentPage paymentPageInstance = new PaymentPage(page);
//        paymentPageInstance.processPayment();

        CheckoutOvevirewPage checkoutOvevirewPageInstance = new CheckoutOvevirewPage(page);
        checkoutOvevirewPageInstance.placeOrder();







        homePageInstance.logoutFromApplication();






        Thread.sleep(6500);


        page.close();
        browser.close();
        playwright.close();






    }
}
