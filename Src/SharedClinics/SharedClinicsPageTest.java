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
import static com.codeborne.selenide.Selenide.open;
import static com.codeborne.selenide.Selenide.sleep;

public class SharedClinicsPageTest {

    final LoginPage loginPage = new LoginPage();
    final SharedClinics sharedClinics = new SharedClinics();
    final AccessCredentials access = new AccessCredentials();

    public String searchText = "abc";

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

    //Verify the Shared Clinic Page
    @Test
    public void sharedClinicPage() {
        open(access.loginPageUrl);
        sharedClinics.divSharedClinics2.click();
        sharedClinics.divSharedClinics.should(Condition.exist);
        sharedClinics.divSharedClinics.shouldNotBe(Condition.empty);
        sharedClinics.inputSearchBox.should(Condition.exist);
        sharedClinics.iSearch.should(Condition.exist);
        sharedClinics.spanNewSharedClinic.should(Condition.exist);
        sharedClinics.linkNewSharedClinic.should(Condition.exist);
        sharedClinics.linkNewSharedClinic.should(Condition.enabled);
        sharedClinics.divClinic.should(Condition.exist);
        sharedClinics.divClinic.shouldNotBe(Condition.empty);
        sharedClinics.linkClinic.should(Condition.enabled);
        sharedClinics.linkClinic.click();
        sharedClinics.divViewSharedClinic.should(Condition.exist);
    }

    //Verify the search button is working.Currently using a search string which is not present in the Shared clinic list
    @Test
    public void searchButton() {
        open(access.loginPageUrl);
        sharedClinics.divSharedClinics2.click();
        sharedClinics.inputSearchBox.sendKeys(searchText);
            sleep(1000);
        sharedClinics.divClinic.shouldBe(Condition.empty);
    }

    //Test Back Button is working and navigating back to BlueEye Dashboard
    @Test
    public void backButton() {
        open(access.loginPageUrl);
        sharedClinics.divSharedClinics2.click();
        sharedClinics.linkBack.should(Condition.exist);
        sharedClinics.linkBack.shouldBe(Condition.enabled);
        sharedClinics.linkBack.click();
        sharedClinics.divBlueEyeDashboard.should(Condition.exist);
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
