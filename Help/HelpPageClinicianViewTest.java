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

public class HelpPageClinicianViewTest {

    final LoginPage loginPage = new LoginPage();
    final HelpPage helpPage = new HelpPage();
    final AccessCredentials access = new AccessCredentials();

    private void doLogin() {
        open(access.loginPageUrl);
        //Enter username and password
        if (loginPage.inputEmail.exists()) {
            loginPage.inputEmail.sendKeys(access.clinicianUsername);
            loginPage.inputPassword.sendKeys(access.clinicianPassword);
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
    public void manualsAccess_Clinician() {
        open(access.loginPageUrl);
        helpPage.linkHelp2.click();
        helpPage.spanQuickTroubleshootingChecklistAvailable.should(Condition.exist);
        helpPage.linkHere.should(Condition.exist);
        helpPage.linkHere.click();
        sleep(2000);
        helpPage.divSystemNotificationsContainer.should(Condition.exist);
        helpPage.linkBack.click();
        helpPage.spanClinicianQuickstartAvailable2.should(Condition.exist);
        helpPage.linkDownload9.should(Condition.exist);
        helpPage.linkDownload9.click();
        sleep(2000);
        helpPage.spanClinicianUserManualAvailable2.should(Condition.exist);
        helpPage.linkDownload10.should(Condition.exist);
        helpPage.linkDownload10.click();
        sleep(2000);
        helpPage.divFrequentlyAskedQuestions.should(Condition.exist);
    }
}
