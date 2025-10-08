package pages.selectcategorypage;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.forms.Form;
import aquality.selenium.elements.interfaces.IButton;
import org.openqa.selenium.By;
import testdata.TestData;

public class SelectCategoryPage extends Form {

    private final String browseAllXpath = String.format("//a[contains(@class, 'btnv6_blue_hoverfade')][//span[contains(text(), '%s')]]", TestData.SELECT_CATEGORY_PAGE_BROWSE_ALL_BUTTON_TITLE);
    IButton browseAll = AqualityServices.getElementFactory().getButton(By.xpath(browseAllXpath), "Browse All");

    public SelectCategoryPage() {
       super(By.xpath(String.format("//div[contains(@class,'page_header_ctn')]//h2[text()='%s']", TestData.SELECT_CATEGORY_PAGE_TITLE)),"Action page logo");
    }

//    opening page with action games
       public void chooseActions() {
        CategoriesMenu categoriesMenu = new CategoriesMenu();
        categoriesMenu.selectAction();
        browseAll.state().waitForDisplayed();
        browseAll.clickAndWait();
    }


}
