package PageObjects;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class CheckoutOvevirewPage {
    private final Page page;
    private final Locator placeOrderButton;
    private final Locator backToHomeButton;


    public CheckoutOvevirewPage(Page page){
        this.page = page;
        this.placeOrderButton = page.getByText("PLACE ORDER");
        this.backToHomeButton = page.getByText("Back to Shop");
    }

    public void placeOrder(){
        placeOrderButton.click();
        backToHomeButton.click();
    }

}
