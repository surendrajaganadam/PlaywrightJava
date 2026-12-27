package PageObjects;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class PaymentPage {

    private final Page page;
    private final Locator cardNumberTextField;
    private final Locator exipiryDateTextField;
    private final Locator cvvNumberTxtField;
    private final Locator coupnCodeTextField;
    private final Locator applyCouponButton;
    private final Locator continueButton;


public PaymentPage(Page page){
    this.page= page;
    this.cardNumberTextField = page.getByPlaceholder("Enter card number");
    this.exipiryDateTextField = page.getByPlaceholder("Enter expiry MM/YY");
    this.cvvNumberTxtField = page.getByPlaceholder("Enter CVV");
    this.coupnCodeTextField = page.getByPlaceholder("Enter coupon code");
    this.applyCouponButton = page.getByTestId("apply-coupon");
    this.continueButton = page.getByText("Continue");
}


public void processPayment(String cardNumber, String expiryDate, String cvvNumber, String couponCode){
    cardNumberTextField.fill(cardNumber);
    exipiryDateTextField.fill(expiryDate);
    cvvNumberTxtField.fill(cvvNumber);
    coupnCodeTextField.fill(couponCode);
    applyCouponButton.click();
    continueButton.click();
}



}
