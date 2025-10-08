package pages.selectcategorypage;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.elements.interfaces.IButton;
import org.openqa.selenium.By;
import testdata.TestData;

public class CategoriesMenu {

//    selecting actions games from menu
    public void selectAction (){
        String actionTitle = TestData.SELECT_CATEGORY_PAGE_ACTION_TAG_TITLE;
        String categoryButtonXpath = "//*[text() ='%s']";
        IButton actionCategory = AqualityServices.getElementFactory().getButton(By.xpath(String.format(categoryButtonXpath, actionTitle)), "Actions");
        actionCategory.clickAndWait();
    }

}
