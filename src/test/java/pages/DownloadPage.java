package pages;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.TimeoutException;
import testdata.TestData;

import java.io.File;
import java.time.Duration;


public class DownloadPage extends Form {
    private final File downloadeFile = new File(TestData.filePath);

    public DownloadPage() {
        super(By.xpath("//div[@class ='about_greeting_header']"),"Download page header");
    }

    IButton downloadSteamButton = AqualityServices.getElementFactory().getButton(By.xpath("//a[contains(@class,'about_install_steam_link')]"), "Download Steam");
    public void downloadSteam(){
        downloadSteamButton.state().waitForDisplayed();
        downloadSteamButton.clickAndWait();
    }

    public boolean doesFileExist(){
        try {
            new WebDriverWait(AqualityServices.getBrowser().getDriver(), Duration.ofSeconds(TestData.waitingDurationSeconds)).until(driver -> downloadeFile.exists());
        }

        catch (TimeoutException exception){
            return false;
        }
        return true;
    }


}
