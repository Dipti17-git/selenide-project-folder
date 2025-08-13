package net.redzinc.becloud.testing.hotdeskadvancedtesting.SharedClinics;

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

public class ViewUpdateSharedClinicsTest {
    final LoginPage loginPage = new LoginPage();
    final SharedClinics sharedClinics = new SharedClinics();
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
        sharedClinics.divSharedClinics2.click();
        sharedClinics.sectionClinicWelcomeTesting.should(Condition.exist);
        sharedClinics.labelClinicWelcomeTesting.shouldNotBe(Condition.empty);
    }

    //Test Shared Clinics page view
    @Test
    public void viewSharedClinicPageTest() {
        open(access.loginPageUrl);
        sharedClinics.divSharedClinics2.click();
        sharedClinics.linkClinic.click();
        sharedClinics.divViewSharedClinic.should(Condition.exist);
        sharedClinics.labelClinicName2.should(Condition.exist);
        sharedClinics.inputAreaName.should(Condition.exist);
        sharedClinics.inputAreaName.should(Condition.editable);
        sharedClinics.labelUserGroup2.should(Condition.exist);
        sharedClinics.selectDepartmentBinding2.should(Condition.exist);
        sharedClinics.labelClinicLink2.should(Condition.exist);
        sharedClinics.linkArea.should(Condition.exist);
        sharedClinics.linkArea.should(Condition.enabled);
        sharedClinics.labelAccessList.should(Condition.exist);
        sharedClinics.inputAreaAccess.should(Condition.exist);
        sharedClinics.buttonChangeAccessList.should(Condition.exist);
        sharedClinics.buttonChangeAccessList.should(Condition.enabled);
        sharedClinics.labelCurrentStatus.should(Condition.exist);
        sharedClinics.inputAreaStatus.should(Condition.exist);
        sharedClinics.linkBack2.should(Condition.exist);
        sharedClinics.buttonLockClinic.should(Condition.exist);
        sharedClinics.buttonLockClinic.should(Condition.enabled);
        sharedClinics.buttonCreateWaitingArea.should(Condition.exist);
        sharedClinics.buttonCreateWaitingArea.should(Condition.enabled);
        sharedClinics.buttonUnlockClinic.should(Condition.exist);
        sharedClinics.buttonUnlockClinic.should(Condition.enabled);
    }

    //Test Lock and Unlock Shared Clinics and the Lock/unlock popup
    @Test
    public void testLockUnlockClinic() {
        open(access.loginPageUrl);
        sharedClinics.divSharedClinics2.click();
        sharedClinics.linkClinic.click();
      if(sharedClinics.inputAreaStatus.has(Condition.cssClass("text-dark")))
       {
        sharedClinics.buttonLockClinic.click();
        sharedClinics.divAreYouSureWant.should(Condition.exist);
        sharedClinics.h5BlueEye.should(Condition.exist);
        sharedClinics.buttonClose.should(Condition.exist);
        sharedClinics.buttonCancel.should(Condition.exist);
        sharedClinics.buttonLockClinic2.click();
        sharedClinics.inputAreaStatus.shouldHave(Condition.cssClass("text-danger"));
       }
       if(sharedClinics.inputAreaStatus.has(Condition.cssClass("text-danger")))
       {
           sharedClinics.buttonUnlockClinic3.click();
           sharedClinics.divAreYouSureWant2.should(Condition.exist);
           sharedClinics.h5BlueEye.should(Condition.exist);
           sharedClinics.buttonClose.should(Condition.exist);
           sharedClinics.buttonCancel.should(Condition.exist);
           sharedClinics.buttonUnlockClinic2.click();
           sharedClinics.inputAreaStatus.shouldHave(Condition.cssClass("text-dark"));
       }
    }

    //Test update Clinic Name
    @Test
    public void clinicNameUpdate() {
        open(access.loginPageUrl);
        sharedClinics.divSharedClinics2.click();
        sharedClinics.linkClinic.click();
        sharedClinics.inputAreaName.sendKeys("updated");
        sharedClinics.buttonCreateWaitingArea2.click();
        sharedClinics.divCreatingMessage.should(Condition.exist);
        sharedClinics.divCreatedMessage.should(Condition.exist);
    }

    //Test update User group
    @Test
    public void userGroupUpdate() {
        open(access.loginPageUrl);
        sharedClinics.divSharedClinics2.click();
        sharedClinics.linkClinic.click();
        sharedClinics.selectDepartmentBinding.click();
        sharedClinics.selectDepartmentBinding.selectOption(1);
        sleep(1000);
        sharedClinics.buttonCreateWaitingArea2.click();
        sharedClinics.divCreatingMessage.should(Condition.exist);
        sharedClinics.divCreatedMessage.should(Condition.exist);
    }

    //Test ClinicLink Settings button functionality
    @Test
    public void clinicLinkSettingsButton() {
        open(access.loginPageUrl);
        sharedClinics.divSharedClinics2.click();
        sharedClinics.linkClinic.click();
        sharedClinics.linkArea.click();
        sleep(1000);
        sharedClinics.divClinicLinkSettings.should(Condition.exist);
    }

    //Test Access list update
    @Test
    public void accessListUpdate() {
        open(access.loginPageUrl);
        sharedClinics.divSharedClinics2.click();
        sharedClinics.linkClinic.click();
        sharedClinics.buttonChangeAccessList.click();
        sleep(1000);
        sharedClinics.labelModalTitle.should(Condition.exist);
        sharedClinics.inputUser.click();
        sharedClinics.buttonUserListingSave.click();
        sharedClinics.buttonCreateWaitingArea2.click();
        sharedClinics.divCreatingMessage.should(Condition.exist);
        sharedClinics.divCreatedMessage.should(Condition.exist);

    }

    //Test that the Copy Right section is available
    @Test
    public void checkCopyRightSection() {
        open(access.loginPageUrl);
        sharedClinics.divSharedClinics2.click();
        sharedClinics.spanCopyrightRedZinc.should(Condition.exist);
        sharedClinics.spanCopyrightRedZinc.shouldNotBe(Condition.empty);
    }

}
