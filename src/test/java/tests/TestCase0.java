package tests;

import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.categorypage.CategoryPage;
import pages.gamepage.GamePage;
import pages.HomePage;
import pages.selectcategorypage.SelectCategoryPage;

public class TestCase0 extends BaseTest {

    @Test
    public void testGameWithMaxDiscountOnFirstPage() {

        HomePage homePage = new HomePage();
        Assert.assertTrue(homePage.state().waitForDisplayed(), "Home page is not opened");
        homePage.clickCategories();
        homePage.viewAll();

        SelectCategoryPage selectCategoryPage = new SelectCategoryPage();
        Assert.assertTrue(selectCategoryPage.state().waitForDisplayed(), "Select category page is not opened");
        JavascriptExecutor js = browser.getDriver();
        js.executeScript("document.body.style.zoom='90%'");
        selectCategoryPage.chooseActions();

        CategoryPage actionsPage = new CategoryPage();
        Assert.assertTrue(actionsPage.state().waitForDisplayed(), "Category page is not opened");
        actionsPage.state().waitForDisplayed();
        actionsPage.clickTopSellers();
        actionsPage.getListOfGames();
        actionsPage.getTopDiscount();
        actionsPage.goToTopDiscountGame();

        GamePage gamePage = new GamePage();
        Assert.assertTrue(gamePage.state().waitForDisplayed(), "Game page is not opened");
        gamePage.confirmAge();
        Assert.assertEquals(gamePage.getDiscount(),actionsPage.getTopDiscount().getDiscountPercent(), "Discount is different");
        Assert.assertEquals(gamePage.getPrice(),actionsPage.getTopDiscount().getPrice(), "Price is different");
    }
}
