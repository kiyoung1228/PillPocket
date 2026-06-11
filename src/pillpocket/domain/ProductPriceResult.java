package pillpocket.domain;

public class ProductPriceResult {

    private String title;
    private int price;
    private String mallName;
    private String link;

    public ProductPriceResult(String title, int price, String mallName, String link) {
        this.title = title;
        this.price = price;
        this.mallName = mallName;
        this.link = link;
    }

    public String getTitle() {
        return title;
    }

    public int getPrice() {
        return price;
    }

    public String getMallName() {
        return mallName;
    }

    public String getLink() {
        return link;
    }
}