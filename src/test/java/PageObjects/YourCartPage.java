package PageObjects;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class YourCartPage {
    private final Page page;
    private final Locator checkoutButton;

    public YourCartPage(Page page){
        this.page = page;
        this.checkoutButton = page.getByTestId("checkout-btn");
    }


    public void checkOutOperation(){
        checkoutButton.click();
    }
}
