package stepdefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebElement;
import pages.LoginPage;
import utils.PropertiesReader;
import utils.Driver;
import org.junit.Assert;

public class LoginSteps {

    LoginPage loginPage = new LoginPage();

    @Given("İstifadəçi Saucedemo səhifəsinə gedir")
    public void istifadeci_sehifeye_getmeyi() {
        Driver.getDriver().get(PropertiesReader.getProperty("url"));
    }

    @When("İstifadəçi {string} adını daxil edir")
    public void istifadeci_adini_girmeyi(String username) {
        WebElement userBox = loginPage.getUsernameBox();
        userBox.click();
        userBox.sendKeys(username);
    }

    @And("İstifadəçi {string} şifrəsini daxil edir")
    public void sifre_daxil(String password) {
        WebElement passBox = loginPage.getPasswordBox();
        passBox.click();
        passBox.sendKeys(password);
    }

    @And("Login düyməsini sıxır")
    public void login_butonuna_click() {
        loginPage.clickLogin();
    }

    @Then("İstifadəçi ana səhifəyə keçdiyini təsdiqləyir")
    public void ana_sehifeye_kecid_dogrula() {
        String actualUrl = Driver.getDriver().getCurrentUrl();
        String expectedUrl = "https://www.saucedemo.com/inventory.html";
        Assert.assertEquals("Giriş uğursuz oldu!", expectedUrl, actualUrl);
    }

    @Then("İstifadəçi {string} xətasını görməlidir")
    public void xeta_mesajini_dogrula(String expectedMessage) {
        String actualMessage = loginPage.getErrorMessageText();

        org.junit.Assert.assertEquals("Xəta mesajı fərqlidir!", expectedMessage, actualMessage);
    }
}