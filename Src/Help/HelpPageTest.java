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

public class HelpPageTest {

    final LoginPage loginPage = new LoginPage();
    final HelpPage helpPage = new HelpPage();
    final AccessCredentials access = new AccessCredentials();
    String searchText = "abc" ;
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
        helpPage.spanHelp.click();
        helpPage.sectionClinicWelcomeTesting.should(Condition.exist);
        helpPage.labelClinicWelcomeTesting.shouldNotBe(Condition.empty);
    }

    //Tests the Frequently Asked section is available
    @Test
    public void frequentlyAskedQuestionsSection() {
        open(access.loginPageUrl);
        helpPage.spanHelp.click();
        helpPage.divFrequentlyAskedQuestions.should(Condition.exist);
        helpPage.divFrequentlyAskedQuestions.shouldNotBe(Condition.empty);
    }


    //Tests the Search section and search buttons are available
    @Test
    public void searchSection() {
        open(access.loginPageUrl);
        helpPage.spanHelp.click();
        helpPage.divAutoGroup.should(Condition.exist);
        helpPage.inputSearchBox.should(Condition.exist)
                        .shouldBe(Condition.editable);
        helpPage.spanInputGroup.should(Condition.exist);
        helpPage.iSearch.should(Condition.exist);
    }

    //Tests the Search clear button is visible after entering the search text
    @Test
    public void searchSectionClearButton() {
        open(access.loginPageUrl);
        helpPage.spanHelp.click();
        helpPage.buttonClear.should(Condition.exist)
                .shouldBe(Condition.enabled);
        helpPage.inputSearchBox.sendKeys(searchText);
        sleep(1000);
        helpPage.buttonClear.shouldBe(Condition.visible);
        helpPage.buttonClear.click();
        helpPage.buttonClear.shouldBe(Condition.enabled);
    }

    //Tests Troubleshooting page navigation from Help Page
    @Test
    public void helpPageTroubleshooting() {
        open(access.loginPageUrl);
        helpPage.spanHelp.click();
        helpPage.spanQuickTroubleshootingChecklistAvailable.should(Condition.exist);
        helpPage.linkHere.should(Condition.exist);
        helpPage.linkHere.shouldBe(Condition.enabled);
        helpPage.linkHere.click();
        helpPage.divSystemNotificationsContainer.should(Condition.exist);
    }

    //Tests FAQ questions in Help Page are available , the description appears on clicking the
    // question and goes away on collapsing the section
    //This test is failing for other languages only working for English
    @Test
    public void fAQsSection() {
        open(access.loginPageUrl);
        helpPage.spanHelp.click();
        helpPage.spanRegressionFaq.should(Condition.exist);
        helpPage.spanRegressionFaq.shouldBe(Condition.enabled);
        helpPage.buttonCollapse.click();
        sleep(1000);
        helpPage.divFaq.shouldNotBe(Condition.empty);
        helpPage.buttonCollapse.click();
        sleep(1000);
        helpPage.divFaq.shouldBe(Condition.empty);
    }

    //Verify the search button is working.Currently using a search string which is not present in the FAQs list
    @Test
    public void searchFunctionality() {
        open(access.loginPageUrl);
        helpPage.spanHelp.click();
        helpPage.inputSearchBox.sendKeys(searchText);
        sleep(1000);
        helpPage.spanRegressionFaq.shouldBe(Condition.empty);
    }


    //Test that the Copy Right section is available
    @Test
    public void copyRightSection() {
        open(access.loginPageUrl);
        helpPage.spanHelp.click();
        helpPage.spanCopyrightRedZinc.should(Condition.exist);
        helpPage.spanCopyrightRedZinc.shouldNotBe(Condition.empty);
    }

}
