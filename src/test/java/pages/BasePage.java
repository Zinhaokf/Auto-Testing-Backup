package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementNotInteractableException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public abstract class BasePage {

    protected static final String BASE_URL = "https://automationexercise.com";

    private static final String CLOSE_ADS_JS = """
            if (location.hash.indexOf('google_vignette') !== -1) {
                history.replaceState(null, '', location.pathname + location.search);
            }
            document.querySelectorAll("iframe[src*='googlesyndication'], iframe[src*='doubleclick'], iframe[src*='adservice'], iframe[id^='google_ads'], iframe[id^='aswift'], ins.adsbygoogle, div[id*='vignette'], div[id^='google-anno'], div[id^='aswift'], div[id^='google_ads']")
                .forEach(e => e.remove());
            document.body.style.overflow = 'auto';
            """;

    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    /** Xóa quảng cáo Google đang che trang (nếu có). */
    protected void closeAds() {
        ((JavascriptExecutor) driver).executeScript(CLOSE_ADS_JS);
    }

    protected WebElement visible(By locator) {
        closeAds();
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void click(By locator) {
        for (int attempt = 1; attempt <= 3; attempt++) {
            closeAds();
            try {
                visible(locator).click();
                return;
            } catch (ElementNotInteractableException | StaleElementReferenceException e) {
                // quảng cáo còn che hoặc phần tử vừa render lại, thử lại
            }
        }
        // Sau 3 lần vẫn bị che: click bằng JavaScript, bỏ qua lớp quảng cáo
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", visible(locator));
    }

    protected void type(By locator, String text) {
        WebElement element = visible(locator);
        ((JavascriptExecutor) driver).executeScript("arguments[0].focus();", element);
        element.sendKeys(text);
    }

    protected boolean isVisible(By locator) {
        try {
            return visible(locator).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }
}