package pages.categorypage;

import models.Game;
import aquality.selenium.browser.AqualityServices;
import aquality.selenium.core.elements.ElementState;
import aquality.selenium.elements.ElementType;
import aquality.selenium.elements.interfaces.IButton;
import aquality.selenium.elements.interfaces.IElement;
import aquality.selenium.forms.Form;
import org.openqa.selenium.By;
import testdata.TestData;
import utils.CategoryPageUploadingWait;
import utils.GettingGamePrice;
import utils.GettingGameSale;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class CategoryPage extends Form {

    private final String topSellersXpath = String.format("//div[contains(text(), '%s')]", TestData.CATEGORY_PAGE_TOP_SELLERS_TAB_TITLE);
    private final String wishlistXpath = String.format("//div[contains(text(), '%s')]", TestData.CATEGORY_PAGE_WISHLIST_BLOCK_TITLE);

    private final IButton topSellers = AqualityServices.getElementFactory().getButton(By.xpath(topSellersXpath), "Top Sellers", ElementState.EXISTS_IN_ANY_STATE);
    private final IElement wishlist = AqualityServices.getElementFactory().getLabel(By.xpath(wishlistXpath), "Wishlist");
    private final IElement search = AqualityServices.getElementFactory().getLabel(By.xpath("//button[contains(@class, 'ShowContentsButton')]"), "Search");

    private final List<Game> games = new ArrayList<>();
    private Game topDiscountGame = new Game();

    public CategoryPage() {
        super(By.xpath(String.format("//div[contains(@class,'Panel')]//div[text()='%s']", TestData.CATEGORY_PAGE_TITLE)),"Tags page logo");
    }

    public void clickTopSellers() {
        wishlist.getJsActions().scrollIntoView();
        search.getJsActions().scrollIntoView();
        topSellers.state().waitForClickable();
        topSellers.clickAndWait();
    }

    public void getListOfGames() {
//      waiting for games uploading
        CategoryPageUploadingWait.waitingForGamesUpload();

//      creating list of games
        String gameBlockXpath = "//div[contains(@class, 'v9uRg57bwOaPsvAnkXESO')]";
        List<IElement> gameElements = AqualityServices.getElementFactory().findElements(
                By.xpath(gameBlockXpath), ElementType.LABEL);

        for (IElement element : gameElements) {

            String gameTitleXpath = "//div[contains(@class, 'StoreSaleWidgetTitle')]";
            IElement titleDiv = element.findChildElement(By.xpath(gameTitleXpath), ElementType.LABEL);
            String name = titleDiv.getText();

            String gamePriceXpath = "//div[@class='_3j4dI1yA7cRfCvK8h406OB']";
            IElement priceDiv = element.findChildElement(By.xpath(gamePriceXpath), ElementType.LABEL);
            Double price = GettingGamePrice.getGamePrice(priceDiv);

            String gameURLXpath = "//a[contains(@href, 'https://store.steampowered.com/app/')]";
            IElement linkDiv = element.findChildElement(By.xpath(gameURLXpath), ElementType.LINK);
            String steamURL = linkDiv.getAttribute("href");

            String gameSaleXpath = "//div[contains(@class, 'cnkoFkzVCby40gJ0jGGS4')]";
            List<IElement> sales = element.findChildElements(By.xpath(gameSaleXpath), ElementType.LABEL);
            Integer discountPercent = GettingGameSale.getGameSale(sales);

            int number = gameElements.indexOf(element);

            Game game = new Game(name, steamURL, price, discountPercent, number);
            games.add(game);
          }

    }

//    selecting games with top discount
    public Game getTopDiscount(){
        Comparator<Game> byDiscountThenNumber = Comparator
                .comparingDouble(Game::getDiscountPercent)
                .reversed()
                .thenComparing(Game::getNumber);

        games.sort(byDiscountThenNumber);
        topDiscountGame = games.get(0);
        System.out.println(topDiscountGame);
        return topDiscountGame;
    }

//    open page of the game with top discount
    public void goToTopDiscountGame(){
        String TopDiscountGameURL  = topDiscountGame.getSteamUrl();
        AqualityServices.getBrowser().goTo(TopDiscountGameURL);
    }

}

