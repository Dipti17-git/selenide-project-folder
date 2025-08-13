package net.redzinc.becloud.testing.hotdeskadvancedtesting.login;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import net.redzinc.becloud.testing.hotdeskadvancedtesting.AccessCredentials.AccessCredentials;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.edge.EdgeOptions;

import static com.codeborne.selenide.Selenide.clearBrowserCookies;
import static com.codeborne.selenide.Selenide.open;

public class LoginPageTest {

    final LoginPage loginPage = new LoginPage();
    final DirectDashboardPage directDashboardPage = new DirectDashboardPage();
    final AccessCredentials access = new AccessCredentials();
    @BeforeAll
    public static void setUpAll() {
        Configuration.browser = "edge";
        Configuration.browserSize = "1280x800";
        SelenideLogger.addListener("allure", new AllureSelenide());
    }

    @BeforeEach
    public void setUp() {
        // Fix the issue https://github.com/SeleniumHQ/selenium/issues/11750
        Configuration.browserCapabilities = new EdgeOptions().addArguments("--remote-allow-origins=*");
        //Configuration.browserCapabilities = new ChromeOptions().addArguments("--remote-allow-origins=*");
        open(access.loginPageUrl);
    }

    @Test
    public void correctLoginLogoutWorkflow() {
        clearBrowserCookies();
        open(access.loginPageUrl);
        //fill in details for login
        loginPage.inputEmail.sendKeys(access.accountManagerUsername);
        loginPage.inputPassword.sendKeys(access.accountManagerPassword);

        //press login button
        loginPage.buttonSubmitbutton.click();

        //if login worked, the elements from the login page no longer exist
        loginPage.inputEmail.shouldNot(Condition.exist);

        //press the top right menu
        directDashboardPage.linkDropdown.click();
        //press logout on the top right menu
        directDashboardPage.linkModal.click();
        //press logout on the logout modal dialog
        directDashboardPage.buttonSignOut.click();

        //if logout worked, the elements from the dashboard should no longer exist
        directDashboardPage.linkDropdown.shouldNot(Condition.exist);

        //if logout worked, the login page should have the logout banner
        loginPage.divYouHaveBeenSigned.should(Condition.exist);
        //and the logout banner should be visible
        loginPage.divYouHaveBeenSigned.shouldBe(Condition.visible);

    }

    @Test
    public void incorrectLoginWorkflow() {
        clearBrowserCookies();
        open(access.loginPageUrl);
        //fill in details for login
        loginPage.inputEmail.sendKeys("invalid");
        loginPage.inputPassword.sendKeys(access.accountManagerPassword);

        //press login button
        loginPage.buttonSubmitbutton.click();

        //if login worked, the elements from the login page no longer exist
        loginPage.inputEmail.should(Condition.exist);

    }
}
