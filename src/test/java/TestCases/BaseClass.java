package TestCases;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.PropertyUtils;

public class BaseClass {
    Playwright playwright;
    Browser browser;
    Page page;

    @BeforeMethod(alwaysRun = true)
    public void setUp() throws Exception {
        playwright = Playwright.create(); //playwright engine

//        PropertyUtils pr = new PropertyUtils();
//        String browserName = pr.readProperty("src/test/resources/config/config.properties", "browser_engine");
        String browserName = System.getProperty("browserName");


        switch (browserName){
            case "Firefox":
                browser = playwright.firefox().launch();
                break;
            case "Safari":
                browser = playwright.webkit().launch();
                break;
            case "Chrome":
                browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false)); //browser launch
                break;


        }

        page = browser.newPage();

    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(){
        page.close();
        browser.close();
        playwright.close();

    }
}
