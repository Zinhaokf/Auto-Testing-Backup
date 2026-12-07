package tests;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import utils.DataReader;

import java.io.IOException;
import java.util.Map;

import static org.testng.Assert.assertTrue;

public class LoginTest extends BaseTest {

    @DataProvider(name = "accountData")
    public Object[][] accountData() throws IOException {
        return DataReader.toProvider(DataReader.readXls("src/test/resources/data/accounts.xls"));
    }

    @Test(dataProvider = "accountData",
            description = "Login with existing account then logout",
            priority = 2)
    public void loginThenLogout(Map<String, String> account) {
        HomePage home = new HomePage(driver).open()
                .goToLogin()
                .login(account.get("email"), account.get("password"));

        assertTrue(home.isLoggedInAs(account.get("name")), "Đăng nhập thất bại với " + account.get("email"));

        LoginPage login = home.logout();
        assertTrue(login.isLoginFormVisible(), "Logout không đưa về trang login");
    }
}
