package net.redzinc.becloud.testing.hotdeskadvancedtesting.ViewUser;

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

public class ViewUserTest {
 final LoginPage loginPage = new LoginPage();
 final ViewUser viewUser = new ViewUser();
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
  viewUser.divViewUsers.click();
  viewUser.sectionClinicWelcomeTesting.should(Condition.exist);
  viewUser.labelClinicWelcomeTesting.shouldNotBe(Condition.empty);
 }

 //Tests the View Users page components
 @Test
 public void viewUserPage() {
  open(access.loginPageUrl);
  viewUser.divViewUsers.click();
  viewUser.sectionClinicWelcomeTesting.should(Condition.exist);
  viewUser.divAccountUsers.should(Condition.exist);
  viewUser.inputSearchBox.should(Condition.exist);
  viewUser.iSearch.should(Condition.exist);
  viewUser.divUser.should(Condition.exist);
  viewUser.linkUser.should(Condition.exist);
  viewUser.linkBack.should(Condition.exist);
 }

 //Tests the View Users page back button functionality
 @Test
 public void backButton() {
  open(access.loginPageUrl);
  viewUser.divViewUsers.click();
  viewUser.linkBack.should(Condition.exist);
  viewUser.linkBack.click();
  viewUser.divBlueEyeDashboard.should(Condition.exist);
 }

 //Tests the View Users Details Page
 @Test
 public void userDetailsPage() {
  open(access.loginPageUrl);
  viewUser.divViewUsers.click();
  viewUser.linkUser.click();
  viewUser.divProfile.should(Condition.exist);
  viewUser.buttonForceBtn.should(Condition.exist);
  viewUser.linkAnalytics.should(Condition.exist);
  viewUser.linkCallLogs.should(Condition.exist);
  viewUser.buttonLockUser.should(Condition.exist);
  viewUser.linkChangePermissions.should(Condition.exist);
  viewUser.buttonEditProfilePhoto.should(Condition.disabled);

 }


 //Tests the button click navigation
 @Test
 public void buttonNavigation() {
  open(access.loginPageUrl);
  viewUser.divViewUsers.click();
  viewUser.linkUser.click();

  viewUser.buttonForceBtn.click();
  viewUser.divAreYouSureWant.should(Condition.exist);
  sleep(1000);
  viewUser.buttonClose.click();
  sleep(1000);
  viewUser.linkCallLogs.click();
  viewUser.divCallLogs.should(Condition.exist);
  viewUser.linkBack2.click();
  sleep(1000);
  viewUser.linkAnalytics.click();
  viewUser.divAnalytics.should(Condition.exist);
  viewUser.linkBack3.click();
  sleep(1000);
  viewUser.linkChangePermissions.click();
  viewUser.divPermissions.should(Condition.exist);
  viewUser.linkBack4.click();

  sleep(1000);
  if(viewUser.buttonLockUser.isDisplayed()){
   viewUser.buttonLockUser.click();
   viewUser.labelLockModalTitle.should(Condition.exist);
   viewUser.buttonCloseLockModal.click();
  }

  else{

   viewUser.buttonUnlockUser.click();
   viewUser.labelUnlockModalTitle.should(Condition.exist);
   viewUser.buttonCloseUnlockModal.click();
  }
 }

 //Verify the search button is working.Currently using a search string which is not present in the list
 @Test
 public void searchFunctionality() {
  String searchText = "abc";
  open(access.loginPageUrl);
  viewUser.divViewUsers.click();
  viewUser.inputSearchBox.sendKeys(searchText);
  sleep(1000);
  viewUser.divUser.shouldBe(Condition.empty);
 }

 //Test that the Copy Right section in Support Request is available at bottom
 @Test
 public void copyRightSection() {
  open(access.loginPageUrl);
  viewUser.divViewUsers.click();
  viewUser.spanCopyrightRedZinc.should(Condition.exist);
  viewUser.spanCopyrightRedZinc.shouldNotBe(Condition.empty);
 }


}
