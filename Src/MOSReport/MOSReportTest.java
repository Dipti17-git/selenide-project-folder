package net.redzinc.becloud.testing.hotdeskadvancedtesting.MOSReport;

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

public class MOSReportTest {
    final LoginPage loginPage = new LoginPage();
    final MOSReport mosReport = new MOSReport();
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
        mosReport.divReport2.click();
        mosReport.sectionClinicWelcomeTesting.should(Condition.exist);
        mosReport.labelClinicWelcomeTesting.shouldNotBe(Condition.empty);
    }

    //Tests the MOS Report section is available
    @Test
    public void mosReportSection() {
        open(access.loginPageUrl);
        mosReport.divReport2.click();
        mosReport.divReport.should(Condition.exist);
        mosReport.divReport.shouldNotBe(Condition.empty);
    }

    //Tests the Average Score section is available with data
    @Test
    public void averageScoreSection() {
        open(access.loginPageUrl);
        mosReport.divReport2.click();
        mosReport.spanAverageScore.should(Condition.exist);
        mosReport.spanAverageScore.shouldNotBe(Condition.empty);
        mosReport.pThisTheAverageScore.should(Condition.exist);
        mosReport.pThisTheAverageScore.shouldNotBe(Condition.empty);
        mosReport.divAccountStars.should(Condition.exist);
        mosReport.liAverageScore.should(Condition.exist);
        mosReport.liAverageScore.shouldNotBe(Condition.empty);
        mosReport.liResultGeneratedBasedScores.should(Condition.exist);
        mosReport.liResultGeneratedBasedScores.shouldNotBe(Condition.empty);
    }


    //Tests the User MoS section is available
    @Test
    public void userMosSection() {
        open(access.loginPageUrl);
        mosReport.divReport2.click();
        mosReport.spanUser.should(Condition.exist);
        mosReport.spanUser.shouldNotBe(Condition.empty);
    }

    //Tests the User MoS section has data in four parts
    @Test
    public void userMosSectionData() {
        open(access.loginPageUrl);
        mosReport.divReport2.click();
        mosReport.divEmail.should(Condition.exist);
        mosReport.divEmail.shouldNotBe(Condition.empty);
        mosReport.spanStars.should(Condition.exist);
        mosReport.iStar.should(Condition.exist);
        mosReport.spanFontBold.should(Condition.exist);
        mosReport.spanFontBold.shouldNotBe(Condition.empty);
        mosReport.span.should(Condition.exist);
        mosReport.span.shouldNotBe(Condition.empty);
    }

    //Tests the Back button
    @Test
    public void backButton() {
        open(access.loginPageUrl);
        mosReport.divReport2.click();
        mosReport.linkBack.should(Condition.exist);
        mosReport.linkBack.shouldBe(Condition.enabled);
        mosReport.linkBack.click();
        sleep(1000);
        mosReport.divBlueEyeDashboard.should(Condition.exist);
    }

    @Test
    public void copyRightSection() {
        open(access.loginPageUrl);
        mosReport.divReport2.click();
        mosReport.spanCopyrightRedZinc.should(Condition.exist);
        mosReport.spanCopyrightRedZinc.shouldNotBe(Condition.empty);
    }

}
