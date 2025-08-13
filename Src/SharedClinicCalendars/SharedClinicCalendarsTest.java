package net.redzinc.becloud.testing.hotdeskadvancedtesting.SharedClinicCalendars;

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

public class SharedClinicCalendarsTest {

  final LoginPage loginPage = new LoginPage();
  final SharedClinicCalendars sharedClinicCalendars = new SharedClinicCalendars();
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
    sharedClinicCalendars.div.click();
    sharedClinicCalendars.sectionClinicWelcomeTesting.should(Condition.exist);
    sharedClinicCalendars.labelClinicWelcomeTesting.shouldNotBe(Condition.empty);
  }

  //Tests the Shared Clinic Calendars page
  @Test
  public void sharedClinicCalendarsPage() {

    open(access.loginPageUrl);
    sharedClinicCalendars.div.click();
    sharedClinicCalendars.divSharedClinicCalendars2.should(Condition.exist);
    sharedClinicCalendars.labelClinicWelcomeTesting.shouldNotBe(Condition.empty);
    sharedClinicCalendars.inputSearchBox.should(Condition.exist);
    sharedClinicCalendars.iSearch.should(Condition.exist);
    sharedClinicCalendars.linkDentist.should(Condition.exist);
    sharedClinicCalendars.linkBack.should(Condition.exist);
  }

  //Tests the Shared Clinic Appointment page
  @Test
  public void sharedClinicAppointmentPage() {

    open(access.loginPageUrl);
    sharedClinicCalendars.div.click();
    sharedClinicCalendars.linkDentist.click();
    sharedClinicCalendars.spanCalendarFor.should(Condition.exist);
    sharedClinicCalendars.linkNewAppointment.should(Condition.exist);
    sharedClinicCalendars.linkNewAppointment.should(Condition.enabled);
    sharedClinicCalendars.buttonTodaybtn.should(Condition.exist);
    sharedClinicCalendars.buttonTodaybtn.should(Condition.enabled);
    sharedClinicCalendars.divCalendarview.should(Condition.exist);
    sharedClinicCalendars.inputExportAppointments.should(Condition.exist);
    sharedClinicCalendars.linkBack2.should(Condition.exist);

  }


  //Verify the search button is working.Currently using a search string which is not present in the FAQs list
  @Test
  public void searchFunctionality() {
    String searchText = "abc";

    open(access.loginPageUrl);
    sharedClinicCalendars.div.click();
    sharedClinicCalendars.inputSearchBox.sendKeys(searchText);
    sleep(1000);
    sharedClinicCalendars.divDentistEnt.shouldBe(Condition.empty);
  }


  //Test Back button navigation
  @Test
  public void backButton() {

    open(access.loginPageUrl);
    sharedClinicCalendars.div.click();
    sharedClinicCalendars.linkDentist.click();
    sharedClinicCalendars.linkBack.should(Condition.exist);
    sharedClinicCalendars.linkBack.click();
    sharedClinicCalendars.divSharedClinicCalendars2.should(Condition.exist);
  }


  //Test that the Copy Right section in Support Request is available at bottom
  @Test
  public void copyRightSection() {
    open(access.loginPageUrl);
    sharedClinicCalendars.divSharedClinicCalendars.click();
    sharedClinicCalendars.spanCopyrightRedZinc.should(Condition.exist);
    sharedClinicCalendars.spanCopyrightRedZinc.shouldNotBe(Condition.empty);
  }

}

