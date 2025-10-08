package utils;

import aquality.selenium.elements.interfaces.IElement;

public class GettingGamePrice {
    public static Double getGamePrice(IElement iElement) {
        String priceString = iElement.getText().replaceAll("[^0-9.]", "");
        double price = 0.0;
        if (!priceString.isEmpty()){
            price = Double.parseDouble(priceString);
        }
        return price;
    }
}
