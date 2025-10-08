package pages;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;
import testdata.TestData;


public class HomePage extends Form {

    private final String categoriesButtonXpath = String.format("//button[contains (@class, '_175B12uOwmeGBNcSaQFe-Z')][.//div[contains(text(),'%s')]]", TestData.HOME_PAGE_CATEGORY_BUTTON_TITLE);

    IButton categories = AqualityServices.getElementFactory().getButton(By.xpath(categoriesButtonXpath), "Categories");
    IButton viewAllTags = AqualityServices.getElementFactory().getButton(By.xpath("//a[contains(@href, '/tag/browse/')]"), "View all tags");
    IButton downloadButton = AqualityServices.getElementFactory().getButton(By.xpath("//a[contains(@class,'header_installsteam_btn')]"), "Download Button");

    public HomePage() {
        super(By.xpath("//div[@class ='home_page_content']"),"Home page content");
    }

//    opening categories tab in the header
    public void clickCategories() {
        categories.state().waitForDisplayed();
        categories.clickAndWait();
    }

//    opening page with all tags
    public void viewAll() {
        viewAllTags.state().waitForDisplayed();
        viewAllTags.clickAndWait();
    }

//    opening page for app downloading
    public void clickDownloadButton(){
        downloadButton.state().waitForDisplayed();
        downloadButton.clickAndWait();
    }
}

