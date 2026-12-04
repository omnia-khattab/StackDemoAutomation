package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SignInPage {
    WebDriver driver;
    WebDriverWait wait;
    By usernameFieldBy = By.id("username");
    By passwordFieldBy = By.id("password");
    By usernameInputBy = By.cssSelector("#username input");
    By passwordInputBy = By.cssSelector("#password input");
    By loginButtonBy = By.id("login-btn");
    By errorMessageBy = By.className("api-error");
    String expectErrorMessageUsername = "Invalid Username";
    String expectErrorMessagePassword = "Invalid Password";
    String expectErrorMessageLocked = "Your account has been locked.";

    public SignInPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public boolean isUsernameFieldDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(usernameFieldBy)).isDisplayed();
    }

    public boolean isPasswordFieldDisplayed() {
        return driver.findElement(passwordFieldBy).isDisplayed();
    }

    public boolean isLoginButtonDisplayed() {
        return driver.findElement(loginButtonBy).isDisplayed();
    }

    public void selectUsername(String username) {
        wait.until(ExpectedConditions.elementToBeClickable(usernameFieldBy)).click();
        selectOption(username);
    }

    public void selectPassword(String password) {
        wait.until(ExpectedConditions.elementToBeClickable(passwordFieldBy)).click();
        selectOption(password);
    }

    // react-select dropdown: open the list, then click the option with the given text
    private void selectOption(String optionText) {
        By optionBy = By.xpath("//div[contains(@id,'-option-') and text()='" + optionText + "']");
        wait.until(ExpectedConditions.elementToBeClickable(optionBy)).click();
    }

    // Type any text in the dropdown, then press Enter to confirm it (without Enter the text is cleared)
    public void typeUsername(String username) {
        wait.until(ExpectedConditions.elementToBeClickable(usernameFieldBy)).click();
        typeAndConfirm(usernameInputBy, username);
    }

    public void typePassword(String password) {
        wait.until(ExpectedConditions.elementToBeClickable(passwordFieldBy)).click();
        typeAndConfirm(passwordInputBy, password);
    }

    // Type in the username dropdown, then press Tab once: this confirms the typed text (focus stays on username)
    public void typeUsernameAndPressTab(String username) {
        wait.until(ExpectedConditions.elementToBeClickable(usernameFieldBy)).click();
        WebElement input = wait.until(ExpectedConditions.presenceOfElementLocated(usernameInputBy));
        input.sendKeys(username);
        input.sendKeys(Keys.TAB);
    }

    // Press Tab on the element that currently has focus
    public void pressTab() {
        driver.switchTo().activeElement().sendKeys(Keys.TAB);
    }

    public String getUsernameFieldText() {
        return driver.findElement(usernameFieldBy).getText();
    }

    public boolean isPasswordInputFocused() {
        WebElement focusedElement = driver.switchTo().activeElement();
        return focusedElement.equals(driver.findElement(passwordInputBy));
    }

    private void typeAndConfirm(By inputBy, String text) {
        WebElement input = wait.until(ExpectedConditions.presenceOfElementLocated(inputBy));
        input.sendKeys(text);
        input.sendKeys(Keys.ENTER);
    }

    public ProductPage clickLoginButton() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButtonBy)).click();
        return new ProductPage(driver);
    }

    public ProductPage loginBy(String username, String password) {
        selectUsername(username);
        selectPassword(password);
        return clickLoginButton();
    }

    public String getActualErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessageBy)).getText();
    }

    public String getExpectErrorMessageUsername() {
        return expectErrorMessageUsername;
    }

    public String getExpectErrorMessagePassword() {
        return expectErrorMessagePassword;
    }

    public String getExpectErrorMessageLocked() {
        return expectErrorMessageLocked;
    }
}
