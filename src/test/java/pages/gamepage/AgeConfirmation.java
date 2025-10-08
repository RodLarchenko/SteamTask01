package pages.gamepage;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.elements.interfaces.IElement;
import org.openqa.selenium.By;
import testdata.TestData;

public class AgeConfirmation {

    private final String viewPageButtonXpath = "//a[@id = 'view_product_page_btn']";
    private final IElement yearPicker = AqualityServices.getElementFactory().getLabel(By.xpath("//select[@name='ageYear']"), "Year Picker");
    private final IElement viewPageButton = AqualityServices.getElementFactory().getLabel(By.xpath(viewPageButtonXpath), "Open page");

    private final String yearXPath = String.format("//option[@value='%d']", TestData.year);
    private final IElement yearSelect = AqualityServices.getElementFactory().getLabel(By.xpath(yearXPath),"Random Year");

//   selecting random valid year from the year-picker
    public void enterAge(){
            if (yearPicker.state().isExist()){
                yearPicker.click();
                yearSelect.click();
            }
            viewPageButton.click();
    }

}
