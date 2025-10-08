package utils;

import aquality.selenium.browser.AqualityServices;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import testdata.TestData;

import java.time.Duration;

public class CategoryPageUploadingWait {
    private static final String firstGameXpath = "//div[contains(@class, 'v9uRg57bwOaPsvAnkXESO')]";

    public static void waitingForGamesUpload(){
        WebDriver driver = AqualityServices.getBrowser().getDriver();
        new WebDriverWait(driver, Duration.ofSeconds(TestData.waitingDurationSeconds))
                .until(ExpectedConditions.presenceOfElementLocated(
                        By.xpath(firstGameXpath)
                ));
    }

}
