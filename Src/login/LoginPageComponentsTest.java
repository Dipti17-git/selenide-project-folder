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

import static com.codeborne.selenide.Selenide.*;

public class LoginPageComponentsTest{

        final LoginPage loginPage = new LoginPage();
        final AccessCredentials access = new AccessCredentials();

        @BeforeAll
        public static void setUpAll() {
            Configuration.browser = "edge";
            Configuration.browserSize = "1280x800";
            SelenideLogger.addListener("allure", new AllureSelenide());
        }

        @BeforeEach
        public void setUp() {
            Configuration.browserCapabilities = new EdgeOptions().addArguments("--remote-allow-origins=*");
        }
        //Test the Login Logout page components
        @Test
        public void loginPageView() {
            clearBrowserCookies();
            open(access.loginPageUrl);
            loginPage.image.should(Condition.exist);
            loginPage.h1WelcomePleaseSign.should(Condition.exist);
            loginPage.inputEmail.should(Condition.exist);
            loginPage.inputPassword.should(Condition.exist);
            loginPage.iSlashRevealspan.should(Condition.exist);
            loginPage.buttonSubmitbutton.should(Condition.exist)
                    .shouldBe(Condition.enabled);
            loginPage.labelRememberMe.should(Condition.exist);
            loginPage.inputRememberMe.should(Condition.exist)
                    .shouldBe(Condition.editable);
            loginPage.divNeedAccount.should(Condition.exist);
            loginPage.divForgotYourPassword.should(Condition.exist);
            loginPage.selectLocales.should(Condition.exist)
                    .shouldBe(Condition.editable);
            loginPage.h6Powered.should(Condition.exist);
            loginPage.imageRzlogosmall.should(Condition.exist);
            loginPage.buttonModal.should(Condition.exist);
            loginPage.pCopyrightRedZinc.should(Condition.exist);

        }

     //This function tests the cookie link navigation in Login Page
    @Test
    public void cookieNavigation() {
        clearBrowserCookies();
        open(access.loginPageUrl);
        loginPage.buttonModal.click();
        loginPage.h5CoockieTitle.should(Condition.exist);
        loginPage.buttonModal2.click();
    }

    //This function tests the Need Account link navigation in Login Page
    @Test
    public void needAccountNavigation() {
        clearBrowserCookies();
        open(access.loginPageUrl);
        sleep(2000);
        loginPage.divNeedAccount.should(Condition.exist);
        loginPage.divNeedAccount.click();
        loginPage.bodySkipContentCallEmail.should(Condition.exist);
    }


    //This function tests the Forgot Password link navigation in Login Page
    @Test
    public void forgetPasswordLinkNavigation() {
        clearBrowserCookies();
        open(access.loginPageUrl);
        loginPage.divForgotYourPassword.click();
        loginPage.buttonSubmit.should(Condition.exist);
        loginPage.inputEmail2.should(Condition.exist);
        loginPage.linkBack.click();

    }
}


