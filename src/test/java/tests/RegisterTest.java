package tests;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import pages.SignupPage;
import utils.DataReader;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import static org.testng.Assert.assertTrue;

public class RegisterTest extends BaseTest {

    @DataProvider(name = "registerData")
    public Object[][] registerData() throws IOException {
        return DataReader.toProvider(DataReader.readCsv("src/test/resources/data/users.csv"));
    }

    @Test(dataProvider = "registerData",
            description = "Register new user with valid data then logout",
            priority = 1)
    public void registerThenLogout(Map<String, String> row) {
        Map<String, String> user = new HashMap<>(row);
        user.put("email", uniqueEmail(row.get("email")));

        SignupPage signup = new HomePage(driver).open()
                .goToLogin()
                .startSignup(user.get("name"), user.get("email"))
                .fillAndSubmit(user);

        assertTrue(signup.isAccountCreated(), "Không thấy thông báo ACCOUNT CREATED!");

        HomePage home = signup.continueToHome();
        assertTrue(home.isLoggedInAs(user.get("name")), "Đăng ký xong nhưng không hiển thị Logged in as");

        LoginPage login = home.logout();
        assertTrue(login.isLoginFormVisible(), "Logout không đưa về trang login");
    }
}
