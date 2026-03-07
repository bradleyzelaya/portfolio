package pages;

import com.microsoft.playwright.Page;

public class LoginPage {

    private Page page;

    // Locators
    private String usernameField = "#username";
    private String passwordField = "#password";
    private String loginButton = "button[type='submit']";
    private String successMessage = ".flash.success";

    public LoginPage(Page page) {
        this.page = page;
    }

    // Navigate to login page
    public void navigate() {
        page.navigate("https://the-internet.herokuapp.com/login");
    }

    // Fill credentials
    public void login(String username, String password) {
        page.fill(usernameField, username);
        page.fill(passwordField, password);
        page.click(loginButton);
    }

    // Check if login success message is visible
    public boolean isLoginSuccessful() {
        return page.locator(successMessage).isVisible();
    }
}