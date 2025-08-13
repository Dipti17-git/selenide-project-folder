package net.redzinc.becloud.testing.hotdeskadvancedtesting.cliniccall;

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

public class ClinicCallPageUITest {

    final LoginPage loginPage = new LoginPage();
    final ClinicCallPage ClinicCallPage = new ClinicCallPage();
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
    public void YourUsualBlueEyeText(){
        ClinicCallPage.ClinicMenu.click();
        ClinicCallPage.divYourUsualBlueEye.shouldNotBe(Condition.empty);
        ClinicCallPage.divYourUsualBlueEye.should(Condition.exist);
    }
    @Test
    public void FindOutMoreLink(){
        ClinicCallPage.ClinicMenu.click();
        ClinicCallPage.linkFindOutMore.should(Condition.exist);
        ClinicCallPage.linkFindOutMore.shouldBe(Condition.enabled);
    }
    @Test
    public void NewAppointment(){
        ClinicCallPage.ClinicMenu.click();
        ClinicCallPage.linkNewAppointment.should(Condition.exist);
        ClinicCallPage.linkNewAppointment.shouldBe(Condition.enabled);
    }
    @Test
    public void SearchBox(){
        ClinicCallPage.ClinicMenu.click();
        ClinicCallPage.inputSearchbox.should(Condition.exist);
        ClinicCallPage.inputSearchbox.shouldBe(Condition.editable);
    }
    @Test
    public void SearchIcon(){
        ClinicCallPage.ClinicMenu.click();
        ClinicCallPage.searchIcon.should(Condition.exist);
        ClinicCallPage.searchIcon.shouldBe(Condition.enabled);
    }
    @Test
    public void ViewPersonalClinic(){
        ClinicCallPage.ClinicMenu.click();
        ClinicCallPage.linkViewClinic.should(Condition.exist);
        ClinicCallPage.linkViewClinic.shouldBe(Condition.enabled);
    }


}
