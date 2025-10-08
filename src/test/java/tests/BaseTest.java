package tests;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.browser.Browser;
import org.testng.annotations.*;
import testdata.TestData;

public class BaseTest {
    protected Browser browser;
    protected static String locale = "en";

    public static String getLocale() {
        return locale;
    }
    public static Browser getBrowser() {
        return AqualityServices.getBrowser();
    }

    @BeforeMethod
    @Parameters({"browserName", "driverSettings.chrome.options.intl.accept_languages"})
    public void setUp(@Optional("chrome") String browserName, @Optional("en") String accept_languages) {
        browser = getBrowser();
        browser.maximize();
        locale = accept_languages;
        browser.goTo(TestData.URL);
        browser.waitForPageToLoad();
    }

    @AfterMethod
    public void tearDown() {
      if (browser != null) {
      browser.quit();
      }
    }
}


