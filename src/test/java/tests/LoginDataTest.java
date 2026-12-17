package tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import pages.LoginPage;

public class LoginDataTest extends BaseTest {

    LoginPage loginPage;

    @BeforeMethod
    public void initPages() {
        loginPage = new LoginPage(driver);
    }

    @DataProvider(name = "validUsers")
    public Object[][] validUsers() {
        return new Object[][] {
            {"standard_user", "secret_sauce"},
            {"problem_user", "secret_sauce"},
            {"visual_user", "secret_sauce"}
        };
    }

    @DataProvider(name = "invalidLogins")
    public Object[][] invalidLogins() {
        return new Object[][] {
            {"locked_out_user", "secret_sauce", "locked out"},
            {"standard_user", "wrong_pass", "do not match"},
            {"wrong_user", "secret_sauce", "do not match"},
            {"", "secret_sauce", "Username is required"},
            {"standard_user", "", "Password is required"}
        };
    }

    @Test(dataProvider = "validUsers")
    public void validLoginDataTest(String user, String pass) {
        loginPage.login(user, pass);
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
    }

    @Test(dataProvider = "invalidLogins")
    public void invalidLoginDataTest(String user, String pass, String expectedError) {
        loginPage.login(user, pass);
        Assert.assertTrue(loginPage.getErrorMessage().contains(expectedError));
    }
}