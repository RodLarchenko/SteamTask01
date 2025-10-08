package pages.gamepage;

import aquality.selenium.browser.AqualityServices;
import aquality.selenium.elements.interfaces.IElement;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;
import testdata.TestData;

public class GamePage extends Form {

    public GamePage() {
        super(By.xpath("//div[@class ='game_page_background game']"),"Game page background");
    }

//   inputing random valid birthdate

    AgeConfirmation ageConfirmation = new AgeConfirmation();
    public void confirmAge(){
        String adultCheckXpath = "//h2[contains(text(), '%s')]";
        IElement adultCheck = AqualityServices.getElementFactory().getLabel(By.xpath(String.format(adultCheckXpath, TestData.ADULT_CHECK_TEXT)), "Adult Check");
        if (adultCheck.state().isExist()) {
            ageConfirmation.enterAge();
        }
    }

//   getting price of the app

    public double getPrice(){
        final IElement priceBlock = AqualityServices.getElementFactory().getLink(By.xpath("//div[@class = 'game_area_purchase_game_wrapper']//div[@class = 'discount_final_price']"), "Price Block");
        String priceString = priceBlock.getText().replaceAll("[^0-9.]", "");
        return Double.parseDouble(priceString);
    }

//   getting discount of the app

    public int getDiscount(){
        final IElement discountBlock = AqualityServices.getElementFactory().getLink(By.xpath("//div[@class = 'game_area_purchase_game_wrapper']//div[@class = 'discount_pct']"), "Discount Block");
        String discountString = discountBlock.getText().replaceAll("[^0-9.]", "");
        return Integer.parseInt(discountString);
    }

}
