package net.redzinc.becloud.testing.hotdeskadvancedtesting.SessionSettings;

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
import static com.codeborne.selenide.Selenide.open;

public class SessionSettingsTest {

    final LoginPage loginPage = new LoginPage();
    final SessionSettings sessionSettings = new SessionSettings();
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


    //Tests the Top Header texts are available
    @Test
    public void topHeaderText() {
        open(access.loginPageUrl);
        sessionSettings.divSessionSettings.click();
        sessionSettings.sectionClinicWelcomeTesting.should(Condition.exist);
        sessionSettings.labelClinicWelcomeTesting.shouldNotBe(Condition.empty);
    }


    //Tests the Session Settings page components
    @Test
    public void sessionSettingsPage() {
        open(access.loginPageUrl);
        sessionSettings.divSessionSettings.click();
        sessionSettings.labelInactivityTimeout.should(Condition.exist);
        sessionSettings.spanTimeoutLabel.should(Condition.exist);
        sessionSettings.buttonEdit.should(Condition.exist);
        sessionSettings.linkCloseSpecModal.should(Condition.exist);
    }


    //Tests the Inactivity Timeout page components
    @Test
    public void inactivityTimeoutPage() {
        open(access.loginPageUrl);
        sessionSettings.divSessionSettings.click();
        sessionSettings.buttonEdit.click();
        sessionSettings.labelModalTitle.should(Condition.exist);
        sessionSettings.pThisSettingStatesThe.should(Condition.exist);
        sessionSettings.labelTimeout.should(Condition.exist);
        sessionSettings.selectSessionTimeoutValues.should(Condition.exist);
        sessionSettings.buttonDisableMandatoryBtn.should(Condition.exist);
        sessionSettings.buttonCloseDisableMandatoryModal.should(Condition.exist);
    }

    //Tests to set the Inactivity Timeout value
    @Test
    public void setInactivityTimeout() {
         int i = 1;
        open(access.loginPageUrl);
        sessionSettings.divSessionSettings.click();
        sessionSettings.buttonEdit.click();
        sessionSettings.selectSessionTimeoutValues.selectOption(i);
        sessionSettings.buttonDisableMandatoryBtn.click();
    }


    //Test that the Copy Right section in Session Settings is available at bottom
    @Test
    public void copyRightSection() {
        open(access.loginPageUrl);
        sessionSettings.divSessionSettings.click();
        sessionSettings.spanCopyrightRedZinc.should(Condition.exist);
        sessionSettings.spanCopyrightRedZinc.shouldNotBe(Condition.empty);
    }
}
