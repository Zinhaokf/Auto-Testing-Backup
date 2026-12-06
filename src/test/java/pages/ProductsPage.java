package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ProductsPage extends BasePage {

    private static final By PAGE_TITLE = By.cssSelector(".features_items h2.title");
    private static final By SEARCH_INPUT = By.id("search_product");
    private static final By SEARCH_BUTTON = By.id("submit_search");
    private static final By CARDS = By.cssSelector(".features_items .product-image-wrapper");
    private static final By CARD_IMAGE = By.cssSelector(".productinfo img");
    private static final By CARD_PRICE = By.cssSelector(".productinfo h2");
    private static final By CARD_NAME = By.cssSelector(".productinfo p");
    private static final By CARD_LINK = By.cssSelector("a[href*='/product_details/']");

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public String pageTitle() {
        return visible(PAGE_TITLE).getText().trim();
    }

    public List<WebElement> productCards() {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(CARDS));
    }

    public boolean hasImage(WebElement card) {
        return card.findElement(CARD_IMAGE).isDisplayed();
    }

    public Map<String, String> listingInfo(WebElement card) {
        Map<String, String> info = new LinkedHashMap<>();
        info.put("name", card.findElement(CARD_NAME).getText());
        info.put("price", card.findElement(CARD_PRICE).getText());
        info.put("url", card.findElement(CARD_LINK).getAttribute("href"));
        return info;
    }

    public ProductsPage search(String keyword) {
        type(SEARCH_INPUT, keyword);
        click(SEARCH_BUTTON);
        wait.until(d -> driver.findElement(PAGE_TITLE).getText().toUpperCase().contains("SEARCHED"));
        wait.until(d -> !d.findElements(CARDS).isEmpty());
        return this;
    }

    public List<String> productNames() {
        // Tự chờ và đọc lại nếu danh sách đang render hoặc phần tử bị làm mới
        return wait.until(d -> {
            List<String> names = new ArrayList<>();
            for (WebElement card : d.findElements(CARDS)) {
                names.add(card.findElement(CARD_NAME).getText());
            }
            return names.isEmpty() ? null : names;
        });
    }
}
