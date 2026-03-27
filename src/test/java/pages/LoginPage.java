package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import utils.Driver;

public class LoginPage {

    private By usernameField = By.id("user-name");
    private By passwordField = By.id("password");
    private By loginBtn = By.id("login-button");
    private By errorMsg = By.xpath("//h3[@data-test='error']");

    public String getErrorMessageText() {
        return Driver.getDriver().findElement(errorMsg).getText();
    }

    public WebElement getUsernameBox() {
        return Driver.getDriver().findElement(usernameField);
    }

    public WebElement getPasswordBox() {
        return Driver.getDriver().findElement(passwordField);
    }

    public void clickLogin() {
        Driver.getDriver().findElement(loginBtn).click();
    }



}