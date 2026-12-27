package PageObjects;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class CheckoutInfoPage {
    private final Page page;
    private final Locator workAddress;
    private final Locator continueButton;


    public CheckoutInfoPage(Page page){
        this.page = page;
        this.workAddress = page.getByTestId("addr-work");
        this.continueButton = page.getByTestId("continue-payment");
    }

    public void selectAddress(){
        workAddress.click();
        continueButton.click();
    }
}
