package models;

public class Game {
    private final String name;
    private final String steamUrl;
    private final Double price;
    private final Integer discountPercent;
    private final Integer number;

    public Game() {
        this.name = "";
        this.steamUrl = "";
        this.price = 0.0;
        this.discountPercent = 0;
        this.number = 0;
    }

    public Game(String name, String steamUrl, double price, int discountPercent, int number) {
        this.name = name;
        this.steamUrl = steamUrl;
        this.price = price;
        this.discountPercent = discountPercent;
        this.number = number;
    }

    public String getSteamUrl() {
        return steamUrl;
    }
    public double getPrice() {
        return price;
    }
    public int getDiscountPercent() {
        return discountPercent;
    }
    public int getNumber() {
        return number;
    }

    @Override
    public String toString() {
        return "Forms.Game{" +
                "name='" + name + '\'' +
                ", steamUrl='" + steamUrl + '\'' +
                ", price=" + price +
                ", number=" + number +
                ", discountPercent='" + discountPercent + '\'' +
                '}';
    }
}
