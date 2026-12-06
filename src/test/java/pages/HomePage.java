package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {

    private static final By LOGIN_LINK = By.cssSelector("a[href='/login']");
    private static final By PRODUCTS_LINK = By.cssSelector("a[href='/products']");
    private static final By LOGGED_IN_AS = By.xpath("//li/a[contains(., 'Logged in as')]");
    private static final By LOGOUT_LINK = By.cssSelector("a[href='/logout']");

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public HomePage open() {
        driver.get(BASE_URL);
        return this;
    }

    public LoginPage goToLogin() {
        click(LOGIN_LINK);
        return new LoginPage(driver);
    }

    public ProductsPage goToProducts() {
        click(PRODUCTS_LINK);
        return new ProductsPage(driver);
    }

    public boolean isLoggedInAs(String name) {
        return isVisible(LOGGED_IN_AS) && driver.findElement(LOGGED_IN_AS).getText().contains(name);
    }

    public LoginPage logout() {
        click(LOGOUT_LINK);
        return new LoginPage(driver);
    }
}
