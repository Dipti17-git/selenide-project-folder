package net.redzinc.becloud.testing.hotdeskadvancedtesting.Help;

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
import static com.codeborne.selenide.Selenide.sleep;

public class HelpPageClinicalManagerViewTest {
    final LoginPage loginPage = new LoginPage();
    final HelpPage helpPage = new HelpPage();
    final AccessCredentials access = new AccessCredentials();

    private void doLogin() {
        open(access.loginPageUrl);
        //Enter username and password
        if (loginPage.inputEmail.exists()) {
            loginPage.inputEmail.sendKeys(access.clinicalManagerUsername);
            loginPage.inputPassword.sendKeys(access.clinicalManagerPassword);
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
    public void manualsAccess_ClinicalMgr() {
        open(access.loginPageUrl);
        helpPage.linkHelp3.click();
        helpPage.spanQuickTroubleshootingChecklistAvailable.should(Condition.exist);
        helpPage.linkHere.should(Condition.exist);
        helpPage.linkHere.click();
        sleep(2000);
        helpPage.divSystemNotificationsContainer.should(Condition.exist);
        helpPage.linkBack.click();
        helpPage.spanClinicalManagerQuickstartAvailable2.should(Condition.exist);
        helpPage.linkDownload7.should(Condition.exist);
        helpPage.linkDownload7.click();
        sleep(2000);
        helpPage.spanClinicalManagerUserManual2.should(Condition.exist);
        helpPage.linkDownload8.should(Condition.exist);
        helpPage.linkDownload7.click();
        sleep(2000);
        helpPage.divFrequentlyAskedQuestions.should(Condition.exist);
    }
}
