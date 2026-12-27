package PageObjects;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class HomePage {
    private final Page page;
    private final Locator addToCartButton;
    private final Locator cartLink;
    private final Locator logoutButton;


    public HomePage(Page page){
        this.page = page;
        this.addToCartButton = page.getByTestId("add-c1");
        this.cartLink = page.getByTestId("cart-link");
        this.logoutButton = page.locator("#logoutBtn");
    }


    public void addProductToCart(){
        addToCartButton.click();
        cartLink.click();
    }


    public void logoutFromApplication(){
        logoutButton.click();
    }


}
