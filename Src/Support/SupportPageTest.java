package net.redzinc.becloud.testing.hotdeskadvancedtesting.Support;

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
import static com.codeborne.selenide.Selenide.*;


public class SupportPageTest  {

    final LoginPage loginPage = new LoginPage();
    final SupportPage supportPage = new SupportPage();
    final AccessCredentials access = new AccessCredentials();
    String supportPageMessage = "Testing BlueEye Clinic";
    String supportPageMsgNumber = "1234565";
    String supportPageMsgSpecialChar = "!#@/(&)%";

    int issueTypeIndex = 0;

    //Tests the Login to the Blue Eye Application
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
        supportPage.spanSupport.click();
        supportPage.sectionClinicWelcomeTesting.should(Condition.exist);
        supportPage.labelClinicWelcomeTesting.shouldNotBe(Condition.empty);
    }

    //Tests the Support Header section is available
    @Test
    public void supportHeaderSection() {
        open(access.loginPageUrl);
        supportPage.spanSupport.click();
        supportPage.divSupportRequest.should(Condition.exist);
        supportPage.divSupportRequest.shouldNotBe(Condition.empty);
        supportPage.divSupportRequest.shouldHave(Condition.cssClass("font-weight-bold"));

    }

    //Tests the Issue Type section and Message label are available and the dropdown is editable
    @Test
    public void issueTypeSection() {
        open(access.loginPageUrl);
        supportPage.spanSupport.click();
        supportPage.labelIssueType
                .should(Condition.exist)
                .shouldNotBe(Condition.empty);
        supportPage.selectIssueType
                .should(Condition.exist)
                .shouldNotBe(Condition.empty);
        supportPage.selectIssueType.click();
        supportPage.selectIssueType.shouldBe(Condition.editable);
        supportPage.labelMessage .should(Condition.exist)
                .shouldNotBe(Condition.empty);
    }

    //Tests the Send Support Request button is enabled and the icomment is available
    @Test
    public void buttonCheck() {
        open(access.loginPageUrl);
        supportPage.spanSupport.click();
        supportPage.buttonSendSupportRequest.shouldBe(Condition.enabled);
        supportPage.iQuestionCircle.should(Condition.exist);
    }

    //Tests that empty Support Request cannot be sent
    @Test
    public void emptySupportRequest(){
        open(access.loginPageUrl);
        supportPage.spanSupport.click();
        String emptySupportRequest ="";
        supportPage.textareaMessage.clear();
        supportPage.textareaMessage.sendKeys(emptySupportRequest);
        sleep(1000);
        supportPage.buttonSendSupportRequest.click();
        sleep(1000);
        supportPage.divYourSupportRequestHas.shouldNot(Condition.exist);
    }

    //Tests that valid Support Request can be sent successfully
    @Test
    public void validSupportRequest(){
        open(access.loginPageUrl);
        supportPage.spanSupport.click();
        supportPage.textareaMessage.clear();
        supportPage.textareaMessage.sendKeys(supportPageMessage);
        sleep(1000);
        supportPage.buttonSendSupportRequest.click();
        sleep(1000);
        supportPage.divYourSupportRequestHas
                .should(Condition.exist)
                .shouldHave(Condition.cssClass("alert-success"));
    }

    //Tests that Support Request Message accepts Numbers
    @Test
    public void supportRqMsgNumber(){
        open(access.loginPageUrl);
        supportPage.spanSupport.click();
        supportPage.textareaMessage.clear();
        supportPage.textareaMessage.sendKeys(supportPageMsgNumber);
        sleep(1000);
        supportPage.buttonSendSupportRequest.click();
        sleep(1000);
        supportPage.divYourSupportRequestHas
                .should(Condition.exist)
                .shouldHave(Condition.cssClass("alert-success"));
    }

    //Tests that Support Request Message accepts Numbers
    @Test
    public void supportRqMsgSplChar(){
        open(access.loginPageUrl);
        supportPage.spanSupport.click();
        supportPage.textareaMessage.clear();
        supportPage.textareaMessage.sendKeys(supportPageMsgSpecialChar);
        sleep(1000);
        supportPage.buttonSendSupportRequest.click();
        sleep(1000);
        supportPage.divYourSupportRequestHas
                .should(Condition.exist)
                .shouldHave(Condition.cssClass("alert-success"));
    }

    //Tests that valid Support Request can be sent successfully for various dropdown values
    @Test
    public void selectDifferentIssueType() {
        open(access.loginPageUrl);
        supportPage.spanSupport.click();
        for(issueTypeIndex=0;issueTypeIndex<=4;issueTypeIndex++){
            supportPage.selectIssueType.selectOption(issueTypeIndex);
            supportPage.textareaMessage.clear();
            supportPage.textareaMessage.sendKeys(supportPageMessage);
            supportPage.buttonSendSupportRequest.shouldBe(Condition.enabled);
            supportPage.buttonSendSupportRequest.click();
            sleep(1000);
            supportPage.divYourSupportRequestHas
                    .should(Condition.exist)
                    .shouldHave(Condition.cssClass("alert-success"));
        }
    }

    //Test that the Copy Right section in Support Request is available at bottom
    @Test
    public void copyRightSection() {
        open(access.loginPageUrl);
        supportPage.spanSupport.click();
        supportPage.spanCopyrightRedZinc.should(Condition.exist);
        supportPage.spanCopyrightRedZinc.shouldNotBe(Condition.empty);
    }
}
