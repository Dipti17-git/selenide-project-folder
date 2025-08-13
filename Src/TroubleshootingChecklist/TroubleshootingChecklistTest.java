package net.redzinc.becloud.testing.hotdeskadvancedtesting.TroubleshootingChecklist;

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

public class TroubleshootingChecklistTest {

  final LoginPage loginPage = new LoginPage();
  final TroubleshootingChecklist troubleshootingChecklist = new TroubleshootingChecklist();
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
    troubleshootingChecklist.divTroubleshootingChecklist2.click();
    troubleshootingChecklist.sectionClinicWelcomeTesting.should(Condition.exist);
    troubleshootingChecklist.labelClinicWelcomeTesting.shouldNotBe(Condition.empty);
  }

  //Tests the Troubleshooting Checklist page contents
  @Test
  public void troubleShootPageContents() {
    open(access.loginPageUrl);
    troubleshootingChecklist.divTroubleshootingChecklist2.click();
    troubleshootingChecklist.divTroubleshootingChecklist.should(Condition.exist);
    troubleshootingChecklist.divTroubleshootingTools.should(Condition.exist);
    troubleshootingChecklist.spanForInternalUsers.should(Condition.exist);
    troubleshootingChecklist.ulUsersCanPerformTest.shouldNotBe(Condition.empty);
    troubleshootingChecklist.spanForExternalUsers.should(Condition.exist);
    troubleshootingChecklist.ulUsersPerformSelfTest.should(Condition.exist);
    troubleshootingChecklist.divUserCannotHearOthers.should(Condition.exist);
    troubleshootingChecklist.ulEnsureThatTheSystem.should(Condition.exist);
    troubleshootingChecklist.divOthersCannotHearUser.should(Condition.exist);
    troubleshootingChecklist.ulCheckMicrophoneButtonThe.should(Condition.exist);
    troubleshootingChecklist.ulCheckMicrophoneButtonThe2.should(Condition.exist);
    troubleshootingChecklist.divUserCannotSeeOthers.should(Condition.exist);
    troubleshootingChecklist.ulCheckWithOthersAnd.should(Condition.exist);
    troubleshootingChecklist.divOthersCannotSeeUser.should(Condition.exist);
    troubleshootingChecklist.ulCheckCameraButtonThe.should(Condition.exist);
    troubleshootingChecklist.divPoorVideoAudioQuality.should(Condition.exist);
    troubleshootingChecklist.ulCheckAndEnsureThat.should(Condition.exist);
    troubleshootingChecklist.divCannotConnectCall.should(Condition.exist);
    troubleshootingChecklist.liCheckCallLogsFor.should(Condition.exist);
  }

  //Tests the Back button
  @Test
  public void backButton() {
    open(access.loginPageUrl);
    troubleshootingChecklist.divTroubleshootingChecklist2.click();
    troubleshootingChecklist.linkBack.should(Condition.exist);
    troubleshootingChecklist.linkBack.shouldBe(Condition.enabled);
    troubleshootingChecklist.linkBack.click();
    sleep(1000);
    troubleshootingChecklist.divBlueEyeDashboard.should(Condition.exist);
  }


  //Test that the Copy Right section is available
  @Test
  public void checkCopyRightSection() {
    open(access.loginPageUrl);
    troubleshootingChecklist.divTroubleshootingChecklist2.click();
    troubleshootingChecklist.spanCopyrightRedZinc.should(Condition.exist);
    troubleshootingChecklist.spanCopyrightRedZinc.shouldNotBe(Condition.empty);
  }

}
