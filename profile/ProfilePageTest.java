package net.redzinc.becloud.testing.hotdeskadvancedtesting.profile;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import net.redzinc.becloud.testing.hotdeskadvancedtesting.AccessCredentials.AccessCredentials;
import net.redzinc.becloud.testing.hotdeskadvancedtesting.login.LoginPage;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.Random;
import static com.codeborne.selenide.Selenide.*;



public class ProfilePageTest {

    final ProfilePage profilePage =new ProfilePage();
    final LoginPage loginPage = new LoginPage();
    final AccessCredentials access = new AccessCredentials();
    //final Cookie sessionCookie = new Cookie("BlueEyeSession","1234142132");

    private void doLogin() {
        open(access.loginPageUrl);
        //WebDriverRunner.getWebDriver().manage().addCookie(sessionCookie);
        //refresh();

        //Enter username and password
        if (loginPage.inputEmail.exists()) {
            loginPage.inputEmail.sendKeys(access.accountManagerUsername);
            loginPage.inputPassword.sendKeys(access.accountManagerPassword);
            //press login button
            loginPage.buttonSubmitbutton.click();
        }

    }

    private String generateRandomString() {
        final String LETTERS = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
        final Random random = new Random();
        final StringBuilder sb = new StringBuilder(10);
        for (int i = 0; i < 10; i++) {
            final int randomIndex = random.nextInt(LETTERS.length());
            sb.append(LETTERS.charAt(randomIndex));
        }
        return sb.toString();
    }

    @BeforeAll
    public static void setUpAll() {
        Configuration.browserSize = "1280x800";
        Configuration.browser = "edge";
        SelenideLogger.addListener("allure", new AllureSelenide());
    }


    @BeforeEach
    public void setUp() {
        //Configuration.browserCapabilities = new ChromeOptions().addArguments("--remote-allow-origins=*");
        doLogin();
    }

    @Test
    public void SetNameWithRandomName() {

        open(access.loginPageUrl);
        profilePage.spanProfile.click();
        final String newName = generateRandomString();
        //Press Update button
        profilePage.buttonUpdateName.click();

        profilePage.inputNewName.clear();
        profilePage.inputNewName.sendKeys(newName);

        sleep(1000);

        profilePage.buttonSaveNewName.click();

        sleep(1000);

        profilePage.inputName.shouldHave(Condition.value(newName));

    }

    @Test
    public void SetNewSpeciality(){

        open(access.loginPageUrl);
        profilePage.spanProfile.click();

        profilePage.buttonUpdateSpeciality.click();
        sleep(1000);
        //profilePage.inputSpec2.click();

        //:::::This test requires a different approach, rather than a <select> with <option> elements inside
        // this is a group of <input> that have the "name" property all set to the same value
        // each <input> also has an associated <label> element that contains the actual text

        //:::::The approach here would be:
        // 1. actually only create selector for the first and second input (id of spec0 and spec1)
        // 2. create selector for the associated labels
        // 3. if the first input is selected, then select the second one
        // 4. if the first input is not selected, then select the first one
        // 5. there should always be at least two specialities, so it should work

        String selectedLabel;

        //::::::If spec 0 is selected, then we want the text of spec1 and select it
        if(profilePage.inputSpec0.isSelected()) {

            selectedLabel = profilePage.labelInputSpec1.getText();
            profilePage.inputSpec1.setSelected(true);
        } else {
            //::::: Otherwise it is the other way around
            selectedLabel = profilePage.labelInputSpec0.getText();
            profilePage.inputSpec0.setSelected(true);
        }

        profilePage.buttonSaveSpeciality.click();

        sleep(1000);

        profilePage.inputSpectext.shouldHave(Condition.value(selectedLabel),Duration.ofSeconds(2));

    }

    @Test
    public void setNewPatientCare(){

        open(access.loginPageUrl);
        profilePage.spanProfile.click();

        //1store current patient care
        //2open the modal box
        //3select something other than the current one
        //4press save
        //5after 2 seconds the current patient care should be the value we selected

        //1
        String initialCare = profilePage.inputPatientcare.getValue();

        //2
        profilePage.buttonUpdatePrimarycare.click();
        sleep(1000);

        //3
        //we get all the Option element inside the dropdown
        var allOptionTexts = profilePage.patientCareOptions.texts();

        //filter out the first one that is not the same as the initialCare
        var newPatientCare = allOptionTexts.stream()
                .filter(optionText -> !optionText.equals(initialCare))
                .findFirst()
                .get();//here we should actually check if there are other options before trying to use it, hence the warning

        //change the dropdown selection
        profilePage.selectInputNewPatient.selectOptionContainingText(newPatientCare);

        //4
        profilePage.buttonSaveNewPatient.click();
        sleep(1000);
        //5
        profilePage.inputPatientcare.shouldHave(Condition.value(newPatientCare), Duration.ofSeconds(2));


    }

    @Test
    public void SetNewCommunityCare(){

        open(access.loginPageUrl);
        profilePage.spanProfile.click();

        profilePage.buttonUpdateCommunitycare.click();
        String newAutomatedCare = "New Automated Community Care";

       profilePage.inputNewCommunityCare.clear();
       profilePage.inputNewCommunityCare.sendKeys(newAutomatedCare);
       sleep(1000);
       profilePage.buttonSaveNewCommunityCare.click();
        sleep(1000);
        profilePage.inputCommunitycare.shouldHave(Condition.value(newAutomatedCare),Duration.ofSeconds(2));


    }

    @Test
    public void SetNewRole(){


        open(access.loginPageUrl);
        profilePage.spanProfile.click();

      profilePage.RoleUpdatebutton.click();
      String newRole= "Automated Role";

      profilePage.inputRoleTextbox.clear();
      profilePage.inputRoleTextbox.sendKeys(newRole);
      sleep(1000);

      profilePage.buttonSaveNewRole.click();
      sleep(1000);
      profilePage.inputRole.shouldHave(Condition.value(newRole),Duration.ofSeconds(2));



    }

    @Test
    public void SetNewRank(){

        open(access.loginPageUrl);
        profilePage.spanProfile.click();
        profilePage.RankbuttonUpdate.click();
        String newRank="Automated Rank";
        profilePage.inputDropdownRank.clear();
        profilePage.inputDropdownRank.sendKeys(newRank);
        sleep(1000);

        profilePage.buttonSaveNewRank.click();
        sleep(1000);
        profilePage.inputRankTextbox.shouldHave(Condition.value(newRank),Duration.ofSeconds(2));
    }

    @Test
    public void UpdateContactPhone(){

        open(access.loginPageUrl);
        profilePage.spanProfile.click();
        profilePage.ContactPhonebuttonUpdate.click();
        String newContactPhone="9100000000";
        profilePage.inputNewContactPhone.clear();
        profilePage.inputNewContactPhone.sendKeys(newContactPhone);
        sleep(1000);

        profilePage.buttonSaveNewContactPhone.click();
        sleep(1000);
        profilePage.inputContactPhoneTextbox.shouldHave(Condition.value(newContactPhone),Duration.ofSeconds(2));
    }


@Test
    public void SetNewLanguage(){

    open(access.loginPageUrl);
    profilePage.spanProfile.click();

    String initialLanguage = profilePage.selectLangselect.getText();

    //::::::no need to click as language is not hidden inside a modal


    //:::::this was actually set as a selenide element, what we needed was an "ElementsCollection"
    // that can be taken with $$ selector, please check the ProfilePage.java for the change
    var allOptionTexts= profilePage.languageoptions.texts();

    //:::::this only works for lists and the previous implementation was a string
    var newLanguage = allOptionTexts.stream()
            .filter(optionText -> !optionText.equals(initialLanguage))
            .findFirst()
            .get();

    //:::::We actually need to change the selected option before we save
    profilePage.selectLangselect.selectOptionContainingText(newLanguage);

    profilePage.buttonSavePreferences.click();
    sleep(1000);

    //:::::We should check Condition.text and not Condition.value as those are different and we have worked with
    // text in the rest of this method
   profilePage.selectLangselect.shouldHave(Condition.text(newLanguage), Duration.ofSeconds(2));

    profilePage.divAlertSuccess.shouldNotBe(Condition.empty);
    profilePage.selectLangselect.selectOptionContainingText(initialLanguage);
    profilePage.buttonSavePreferences.click();
}
@Test
    public void SetNewRegion(){
    open(access.loginPageUrl);
    profilePage.spanProfile.click();

        String initialRegion=profilePage.selectTimezoneselect.getText();

        var allOptionTexts=profilePage.selectTimezoneoptions.texts();

        var newRegion=allOptionTexts.stream().filter(optionText->!optionText.equals(initialRegion))
                .findFirst()
                .get();
        profilePage.selectTimezoneselect.selectOptionContainingText(newRegion);
        profilePage.buttonSavePreferences.click();
        sleep(1000);
        profilePage.selectTimezoneselect.shouldHave(Condition.text(newRegion),Duration.ofSeconds(2));
        profilePage.divAlertSuccess.shouldNotBe(Condition.empty);

}

@Test
    public void SetNewPhoneRegion(){

        //we create a charset encoder for ascii to help with name selection
        final var ASCIIEncoder = StandardCharsets.US_ASCII.newEncoder();
    open(access.loginPageUrl);
    profilePage.spanProfile.click();
        String initialPhoneRegion = profilePage.selectPhoneregion.getText();
        var allOptionTexts = profilePage.PhoneregionOptions.texts();
        var newPhoneRegion = allOptionTexts.stream().filter(optionText->!optionText.equals(initialPhoneRegion))
                //to help with testing lets only consider countries names with ASCII characters
                .filter(ASCIIEncoder::canEncode)
                .findFirst()
                .get();
        profilePage.selectPhoneregion.selectOptionContainingText(newPhoneRegion);
        profilePage.buttonSavePreferences.click();
        sleep(1000);
        profilePage.selectPhoneregion.shouldHave(Condition.text(newPhoneRegion),Duration.ofSeconds(2));
        profilePage.divAlertSuccess.shouldNotBe(Condition.empty);
}

@Test
    public void SprintVersionText(){
    open(access.loginPageUrl);
    profilePage.spanProfile.click();
        profilePage.sprintVersion.should(Condition.exist);
        profilePage.sprintVersion.shouldNotBe(Condition.empty);
}

@Test
    public void CopyRightMessage(){
    open(access.loginPageUrl);
    profilePage.spanProfile.click();
        profilePage.spanCopyrightRedZinc.should(Condition.exist);
        profilePage.spanCopyrightRedZinc.shouldNotBe(Condition.empty);
}
}
