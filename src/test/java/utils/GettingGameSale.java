package utils;

import aquality.selenium.elements.interfaces.IElement;

import java.util.List;

public class GettingGameSale {
    public static Integer getGameSale( List<IElement> sales) {
        int discountPercent = 0;
        if (!sales.isEmpty()) {
            String discountString = sales.get(0).getText().replaceAll("[^0-9.]", "");
            discountPercent = Integer.parseInt(discountString);
        }
        return discountPercent;
    }
}
