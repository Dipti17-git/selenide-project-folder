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

public class CallEndMessageTest {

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

    //Tests the Top Header texts are available
    @Test
    public void topHeaderText() {
        open(access.loginPageUrl);
        callEndMessage.divCallEndScreenMessage.click();
        callEndMessage.sectionClinicWelcomeTesting.should(Condition.exist);
        callEndMessage.labelClinicWelcomeTesting.shouldNotBe(Condition.empty);
    }


    //Tests the Call End Message section is available
    @Test
    public void callEndMessageSection() {
        open(access.loginPageUrl);
        callEndMessage.divCallEndScreenMessage.click();
        callEndMessage.divCallEndMessage.should(Condition.exist);
        callEndMessage.divCallEndMessage.shouldNotBe(Condition.empty);
    }

    //Tests the Patient section with its description is available
    @Test
    public void callEndMsgPatientSection() {
        open(access.loginPageUrl);
        callEndMessage.divCallEndScreenMessage.click();
        callEndMessage.iAddressCard.should(Condition.exist);
        callEndMessage.divPatient.should(Condition.exist);
        callEndMessage.liThisAllowsSettingCustom.shouldNotBe(Condition.empty);
        callEndMessage.liThisMessageWillShown.shouldNotBe(Condition.empty);
    }

    //Tests the Clinician section with its description is available
    @Test
    public void callEndMsgClinicianSection() {
        open(access.loginPageUrl);
        callEndMessage.divCallEndScreenMessage.click();
        callEndMessage.iAddressCard2.should(Condition.exist);
        callEndMessage.divClinician.should(Condition.exist);
        callEndMessage.liThisAllowsSettingCustom2.shouldNotBe(Condition.empty);
        callEndMessage.liThisMessageWillShown2.shouldNotBe(Condition.empty);
    }

    //Test the Back Button functionality
    @Test
    public void backButton() {
        open(access.loginPageUrl);
        callEndMessage.divCallEndScreenMessage.click();
        callEndMessage.linkBack.should(Condition.enabled);
        callEndMessage.linkBack.click();
        callEndMessage.divBlueEyeDashboard.should(Condition.exist);
    }

    //Test that the Copy Right section is available
    @Test
    public void checkCopyRightSection() {
        open(access.loginPageUrl);
        callEndMessage.divCallEndScreenMessage.click();
        callEndMessage.spanCopyrightRedZinc.should(Condition.exist);
        callEndMessage.spanCopyrightRedZinc.shouldNotBe(Condition.empty);
    }

}
