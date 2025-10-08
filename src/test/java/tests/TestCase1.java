package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DownloadPage;
import pages.HomePage;


public class TestCase1 extends BaseTest {

    @Test
    public void testGameWithMaxDiscountOnFirstPage() {

        HomePage homePage = new HomePage();
        Assert.assertTrue(homePage.state().waitForDisplayed(), "Home page is not opened");
        homePage.clickDownloadButton();

        DownloadPage downloadPage = new DownloadPage();
        Assert.assertTrue(downloadPage.state().waitForDisplayed(), "Download page is not opened");
        downloadPage.downloadSteam();
        Assert.assertTrue(downloadPage.doesFileExist(), "file is not downloaded");
    }
}