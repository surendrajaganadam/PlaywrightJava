package PageObjects;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class LoginPage {

    private final Page page;
    private final Locator usernameTextField;
    private final Locator passwordTextField;
    private final Locator loginButton;


public LoginPage(Page page){
    this.page= page;
    this.usernameTextField = page.getByPlaceholder("Enter username");
    this.passwordTextField = page.getByPlaceholder("Enter password");
    this.loginButton = page.getByText("LOGIN");
}


public void navigateToApplication(){

    page.navigate(System.getProperty("appUrl"));

}

public void loginToApplication(String username, String password){
    usernameTextField.fill(username);
    passwordTextField.fill(password);
    loginButton.click();
}


}
