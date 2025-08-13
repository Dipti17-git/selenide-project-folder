package net.redzinc.becloud.testing.hotdeskadvancedtesting.Logout;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Configuration;

import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import net.redzinc.becloud.testing.hotdeskadvancedtesting.AccessCredentials.AccessCredentials;
import net.redzinc.becloud.testing.hotdeskadvancedtesting.login.LoginPage;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import org.openqa.selenium.edge.EdgeOptions;

import java.time.Duration;

import static com.codeborne.selenide.Selenide.*;

public class LogoutMenuTest {

    final LoginPage loginPage = new LoginPage();
    final LogoutMenuPage logoutMenuPage =new LogoutMenuPage();
    //final Cookie sessionCookie = new Cookie("BlueEyeSession","1234142132");
    final AccessCredentials access = new AccessCredentials();

    private void doLogin() {
        open(access.loginPageUrl);
        //Enter username and password
        if (loginPage.inputEmail.exists()) {
            loginPage.inputEmail.sendKeys(access.accountManagerUsername);
            loginPage.inputPassword.sendKeys(access.accountManagerPassword);
            //press login button
            loginPage.buttonSubmitbutton.click();
        }
    }
        @BeforeAll
        public static void setUpAll() {
            Configuration.browser = "edge";
            Configuration.browserSize = "1280x800";
            SelenideLogger.addListener("allure", new AllureSelenide());
        }

        @BeforeEach
        public void setUp() {
            Configuration.browserCapabilities = new EdgeOptions().addArguments("--remote-allow-origins=*");
            doLogin();
        }

    @Test
    public void sideMenuLogoutButtonShouldShowLogoutModalAndAllowLogout() {

        logoutMenuPage.sideMenuLogoutButton.should(Condition.exist);
        logoutMenuPage.sideMenuLogoutButton.click();
        logoutMenuPage.logoutModal.shouldBe(Condition.visible, Duration.ofSeconds(2));
        logoutMenuPage.logoutModalLogoutButton.click();
        loginPage.inputEmail.should(Condition.exist, Duration.ofSeconds(2));
    }
        @Test
        public void sideMenuLogoutButtonCancelOption() {

            logoutMenuPage.sideMenuLogoutButton.click();
            logoutMenuPage.logoutModal.shouldBe(Condition.visible, Duration.ofSeconds(2));
            logoutMenuPage.logoutModalCancelButton.click();
            logoutMenuPage.labelClinicWelcomeTesting.should(Condition.exist,Duration.ofSeconds(2));

    }

    @Test
    public void dropDownLogoutShouldShowLogoutModal(){

        logoutMenuPage.linkDropdown.click();
        logoutMenuPage.linkModalLogout.click();
        logoutMenuPage.logoutModal.shouldBe(Condition.visible, Duration.ofSeconds(2));
        logoutMenuPage.logoutModalLogoutButton.click();
        loginPage.inputEmail.should(Condition.exist, Duration.ofSeconds(2));
    }

    @Test
    public void dropDownLogoutCancelOption(){

        logoutMenuPage.linkDropdown.click();
        logoutMenuPage.linkModalLogout.click();
        logoutMenuPage.logoutModal.shouldBe(Condition.visible, Duration.ofSeconds(2));
        logoutMenuPage.logoutModalCancelButton.click();
        logoutMenuPage.labelClinicWelcomeTesting.should(Condition.exist,Duration.ofSeconds(2));
    }
}


