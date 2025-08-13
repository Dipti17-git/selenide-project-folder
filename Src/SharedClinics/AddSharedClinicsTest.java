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

import java.security.SecureRandom;

import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.sleep;

/*public class AddSharedClinicsTest {
    final LoginPage loginPage = new LoginPage();
    final SharedClinics sharedClinics = new SharedClinics();
    final AccessCredentials access = new AccessCredentials();
    public String newSharedClinics = "newSharedClinics";
    public int userGroupIndex =  1 ;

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


    //Tests Add Shared Clinic Functionality
    @Test
    public void addSharedClinicsText() {

        //lets try to create a name that does not exist yet, as we are testing creating the clinic name with a valid name
        final String generatedRandomName = newSharedClinics + generateRandomString(10);

        open(access.loginPageUrl);
        sharedClinics.divSharedClinics2.click();
        sharedClinics.linkNewSharedClinic.should(Condition.exist);
        sharedClinics.linkNewSharedClinic.click();
        sharedClinics.divNewSharedClinic.should(Condition.exist);
        sharedClinics.labelClinicName.should(Condition.exist);
        sharedClinics.inputAreaName.sendKeys(generatedRandomName);
        sharedClinics.labelUserGroup.should(Condition.exist);
        sharedClinics.selectDepartmentBinding.selectOption(userGroupIndex);
        sharedClinics.labelClinicLink.should(Condition.exist);
        sharedClinics.labelAccessList.should(Condition.exist);
        sharedClinics.linkChangeAccessList.should(Condition.exist);
        sharedClinics.linkChangeAccessList.click();
        sharedClinics.labelModalTitle.should(Condition.exist);
        sharedClinics.inputUser.should(Condition.exist);
        sharedClinics.inputUser.click();
        sharedClinics.buttonUserListingSave.click();
        sharedClinics.buttonCreateWaitingArea2.click();
        sharedClinics.divCreatedMessage.should(Condition.exist);
        //Verify newly added Shared Clinic in Shared Clinics page
        sharedClinics.createResultText.shouldHave(Condition.cssClass("text-success"));
        sharedClinics.createdOKButton.click();
        sharedClinics.buttonLockClinic.should(Condition.exist);
    }

    //Tests no duplicate shared clinics can be created
    @Test
    public void addingExistingSharedClinic() {
        open(access.loginPageUrl);
        sharedClinics.divSharedClinics2.click();
        sharedClinics.linkClinic.click();
        String clinicName = sharedClinics.inputAreaName.getValue();
        sharedClinics.linkBack.click();
        sharedClinics.linkNewSharedClinic.click();
        sharedClinics.inputAreaName.sendKeys(clinicName);
        sharedClinics.selectDepartmentBinding.click();
        sharedClinics.selectDepartmentBinding.selectOption(1);
        sleep(1000);
        sharedClinics.linkChangeAccessList2.click();
        sharedClinics.inputUser.click();
        sharedClinics.buttonUserListingSave.click();
        sharedClinics.buttonCreateWaitingArea.click();
        sharedClinics.pNameAlreadyUsePlease.shouldHave(Condition.cssClass("text-danger"));

    }

    private static final String CHARACTERS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
    private String generateRandomString(int length) {
        SecureRandom random = new SecureRandom();
        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            int randomIndex = random.nextInt(CHARACTERS.length());
            char randomChar = CHARACTERS.charAt(randomIndex);
            sb.append(randomChar);
        }
        return sb.toString();
    }

}*/
