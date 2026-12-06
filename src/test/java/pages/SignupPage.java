package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.Map;

public class SignupPage extends BasePage {

    private static final By ACCOUNT_INFO_TITLE = By.xpath("//b[contains(., 'Enter Account Information')]");
    private static final By TITLE_MR = By.id("id_gender1");
    private static final By PASSWORD = By.id("password");
    private static final By FIRST_NAME = By.id("first_name");
    private static final By LAST_NAME = By.id("last_name");
    private static final By ADDRESS = By.id("address1");
    private static final By COUNTRY = By.id("country");
    private static final By STATE = By.id("state");
    private static final By CITY = By.id("city");
    private static final By ZIPCODE = By.id("zipcode");
    private static final By MOBILE = By.id("mobile_number");
    private static final By CREATE_BUTTON = By.cssSelector("button[data-qa='create-account']");
    private static final By ACCOUNT_CREATED = By.cssSelector("[data-qa='account-created']");
    private static final By CONTINUE_BUTTON = By.cssSelector("[data-qa='continue-button']");

    public SignupPage(WebDriver driver) {
        super(driver);
    }

    public SignupPage fillAndSubmit(Map<String, String> user) {
        visible(ACCOUNT_INFO_TITLE);
        click(TITLE_MR);
        type(PASSWORD, user.get("password"));
        type(FIRST_NAME, user.get("first_name"));
        type(LAST_NAME, user.get("last_name"));
        type(ADDRESS, user.get("address"));
        new Select(visible(COUNTRY)).selectByVisibleText(user.get("country"));
        type(STATE, user.get("state"));
        type(CITY, user.get("city"));
        type(ZIPCODE, user.get("zipcode"));
        type(MOBILE, user.get("mobile"));
        click(CREATE_BUTTON);
        return this;
    }

    public boolean isAccountCreated() {
        return isVisible(ACCOUNT_CREATED);
    }

    public HomePage continueToHome() {
        click(CONTINUE_BUTTON);
        return new HomePage(driver);
    }
}
