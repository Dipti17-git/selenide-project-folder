package net.redzinc.becloud.testing.hotdeskadvancedtesting.DirectPageUI;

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

import static com.codeborne.selenide.Selenide.open;

public class DirectPageUITest {

    final LoginPage loginPage = new LoginPage();
    final DirectPage directPage = new DirectPage();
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
    public void testCallText() {
        open(access.loginPageUrl);
        directPage.spanDirect.click();
        directPage.divRememberCheckYourMicrophone.shouldNotBe(Condition.empty);
        directPage.divRememberCheckYourMicrophone.shouldHave(Condition.exist, Duration.ofSeconds(2));
        directPage.linkTestCall.shouldBe(Condition.enabled);

    }

    @Test
    public void guidedProfileText() {
        open(access.loginPageUrl);
        directPage.spanDirect.click();
        directPage.divPleaseFillYourProfile.shouldNotBe(Condition.empty);
        directPage.divPleaseFillYourProfile.shouldHave(Condition.exist, Duration.ofSeconds(2));
        directPage.linkGuidedProfile.shouldBe(Condition.enabled);
    }
    @Test
    public void patientSectionButtons(){
        open(access.loginPageUrl);
        directPage.spanDirect.click();
        directPage.inputPatientname.should(Condition.exist);
        directPage.inputPatientname.shouldBe(Condition.editable);
        directPage.inputNumberflag.should(Condition.exist);
        directPage.inputNumberflag.shouldBe(Condition.editable);
        directPage.inputPatientemail.should(Condition.exist);
        directPage.inputPatientemail.shouldBe(Condition.editable);
        directPage.addParticipantButtom.should(Condition.exist);
        directPage.addParticipantButtom.shouldBe(Condition.enabled);
        directPage.addParticipantTop.should(Condition.exist);
        directPage.addParticipantTop.shouldBe(Condition.enabled);
        directPage.showAdvancedCallOptionLink.should(Condition.exist);
        directPage.showAdvancedCallOptionLink.shouldBe(Condition.visible);
    }

    @Test
    public void callButtonShouldExist() {
        open(access.loginPageUrl);
        directPage.spanDirect.click();
        directPage.callButton.should(Condition.exist);
        directPage.callButton.shouldBe(Condition.enabled);
    }

    @Test
    public void clinicSectionButtons() {
        open(access.loginPageUrl);
        directPage.spanDirect.click();
        directPage.clinicCallsTodayButton.should(Condition.exist);
        directPage.clinicCallsTodayButton.shouldBe(Condition.enabled);
        directPage.scheduleClinicCallButton.should(Condition.exist);
        directPage.scheduleClinicCallButton.shouldBe(Condition.enabled);
        directPage.calendarButton.should(Condition.exist);
        directPage.calendarButton.shouldBe(Condition.enabled);
    }

    @Test
    public void smartPhoneRequirementTextbox() {
        open(access.loginPageUrl);
        directPage.spanDirect.click();
        directPage.smartPhoneRequirementsText.should(Condition.exist);
        directPage.smartPhoneRequirementsText.shouldNotBe(Condition.empty);
    }
    @Test
    public void copyRightText(){
        open(access.loginPageUrl);
        directPage.spanDirect.click();
        directPage.spanCopyrightRedZinc.should(Condition.exist);
        directPage.spanCopyrightRedZinc.shouldNotBe(Condition.empty);
    }

}
