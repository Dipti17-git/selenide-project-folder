package net.redzinc.becloud.testing.hotdeskadvancedtesting.Feedback;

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


public class FeedbackPageTest {
    final LoginPage loginPage = new LoginPage();
    final FeedbackPage feedbackPage = new FeedbackPage();
    final AccessCredentials access = new AccessCredentials();
    int feedbackTypeIndex = 0;
    String feedbackMessage = "Test BlueEye Clinic";
    String feedbackMessageNumber = "123456";
    String feedbackMsgSplChar = "!#@/(&)%";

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
        feedbackPage.linkFeedback.click();
        feedbackPage.sectionClinicWelcomeTesting.should(Condition.exist);
        feedbackPage.labelClinicWelcomeTesting.shouldNotBe(Condition.empty);
    }

    //Tests the Top Header section is available
    @Test
    public void feedbackHeaderSection() {
        open(access.loginPageUrl);
        feedbackPage.linkFeedback.click();
        feedbackPage.divFeedback.should(Condition.exist);
        feedbackPage.labelFeedback.shouldNotBe(Condition.empty);
    }

    //Tests the Feedback Type section is available
    @Test
    public void feedbackTypeSection() {
        open(access.loginPageUrl);
        feedbackPage.linkFeedback.click();
        feedbackPage.divFeedbackTypeGeneralComment
                .should(Condition.exist)
                .shouldNotBe(Condition.empty);
        feedbackPage.labelFeedbackType
                .should(Condition.exist)
                .shouldNotBe(Condition.empty);
    }

    //Tests the Submit button is enabled and the icomment is available
    @Test
    public void buttonCheck() {
        open(access.loginPageUrl);
        feedbackPage.linkFeedback.click();
        feedbackPage.buttonSendFeedback.shouldBe(Condition.enabled);
        feedbackPage.iComment.should(Condition.exist);
    }

    //Tests that empty feedback cannot be sent
    @Test
    public void emptyFeedbackMessage(){
        open(access.loginPageUrl);
        feedbackPage.linkFeedback.click();
        String emptyFeedbackMessage ="";
        feedbackPage.textareaMessage.clear();
        feedbackPage.textareaMessage.sendKeys(emptyFeedbackMessage);
        sleep(1000);
        feedbackPage.buttonSendFeedback.click();
        sleep(1000);
        feedbackPage.divThankYouForYour
                .shouldNot(Condition.exist);
    }

    //Tests that valid feedback can be sent successfully
    @Test
    public void validFeedbackMessage(){
        open(access.loginPageUrl);
        feedbackPage.linkFeedback.click();
        feedbackPage.textareaMessage.clear();
        feedbackPage.textareaMessage.sendKeys(feedbackMessage);
        sleep(1000);
        feedbackPage.buttonSendFeedback.click();
        sleep(1000);
        feedbackPage.divThankYouForYour
                .should(Condition.exist)
                .shouldHave(Condition.cssClass("alert-success"));
    }

    //Tests that feedback message area  accepts Numbers
    @Test
    public void feedbackMsgNumber(){
        open(access.loginPageUrl);
        feedbackPage.linkFeedback.click();
        feedbackPage.textareaMessage.clear();
        feedbackPage.textareaMessage.sendKeys(feedbackMessageNumber);
        sleep(1000);
        feedbackPage.buttonSendFeedback.click();
        sleep(1000);
        feedbackPage.divThankYouForYour
                .should(Condition.exist)
                .shouldHave(Condition.cssClass("alert-success"));
    }

    //Tests that feedback message area accepts Special characters
    @Test
    public void feedbackMsgSplChar(){
        open(access.loginPageUrl);
        feedbackPage.linkFeedback.click();
        feedbackPage.textareaMessage.clear();
        feedbackPage.textareaMessage.sendKeys(feedbackMsgSplChar);
        sleep(1000);
        feedbackPage.buttonSendFeedback.click();
        sleep(1000);
        feedbackPage.divThankYouForYour
                .should(Condition.exist)
                .shouldHave(Condition.cssClass("alert-success"));
    }

    //Tests that valid feedback can be sent successfully for various dropdown values
    @Test
    public void selectDifferentFeedbackType() {
        open(access.loginPageUrl);
        feedbackPage.linkFeedback.click();

        for(feedbackTypeIndex=0;feedbackTypeIndex<=3;feedbackTypeIndex++){
            feedbackPage.selectFeedbackType.selectOption(feedbackTypeIndex);
            feedbackPage.textareaMessage.clear();
            feedbackPage.textareaMessage.sendKeys(feedbackMessage);
            feedbackPage.buttonSendFeedback.shouldBe(Condition.enabled);
            feedbackPage.buttonSendFeedback.click();
            sleep(1000);
            feedbackPage.divThankYouForYour
                    .should(Condition.exist)
                    .shouldHave(Condition.cssClass("alert-success"));
        }
    }

    //Test that the Copy Right section is available
    @Test
    public void copyRightSection() {
        open(access.loginPageUrl);
        feedbackPage.linkFeedback.click();
        feedbackPage.spanCopyrightRedZinc.should(Condition.exist);
        feedbackPage.spanCopyrightRedZinc.shouldNotBe(Condition.empty);
    }

}