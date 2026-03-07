package tests;

import com.microsoft.playwright.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest {

    @Test
    public void validLoginTest() {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(true));
            Page page = browser.newPage();

            LoginPage loginPage = new LoginPage(page);
            loginPage.navigate();
            loginPage.login("tomsmith", "SuperSecretPassword!");

            Assert.assertTrue(loginPage.isLoginSuccessful(), "Login should be successful");

            browser.close();
        }
    }
}