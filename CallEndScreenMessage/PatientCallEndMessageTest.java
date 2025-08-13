package net.redzinc.becloud.testing.hotdeskadvancedtesting.CallEndScreenMessage;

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

public class PatientCallEndMessageTest {

    final LoginPage loginPage = new LoginPage();
    final CallEndMessage callEndMessage = new CallEndMessage();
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

    //Tests the Patient call end message functionality.
    @Test
    public void callEndMsgPatient() {
        open(access.loginPageUrl);
        callEndMessage.divCallEndScreenMessage.click();
        callEndMessage.divPatient.click();
        callEndMessage.divPatientCallEndScreen.should(Condition.exist);
        callEndMessage.divAddLinkPleaseUse.should(Condition.exist);
        callEndMessage.divThankYouForUsing.should(Condition.exist);
        callEndMessage.divThankYouForUsing.shouldBe(Condition.editable);
        callEndMessage.divThankYouForUsing.sendKeys("Thank You");
        callEndMessage.buttonSave.click();
        callEndMessage.divMessageUpdated.should(Condition.exist);
    }
}
