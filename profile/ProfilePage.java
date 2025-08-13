package net.redzinc.becloud.testing.hotdeskadvancedtesting.profile;

import com.codeborne.selenide.ElementsCollection;
import com.codeborne.selenide.SelenideElement;


import static com.codeborne.selenide.Selenide.*;

// page_url = https://testing.becloud.redzinc.net/profile
public class ProfilePage {
    
    
    public SelenideElement buttonUpdateName = $("button[id='btnchangename']");//Display name update button
    
    public SelenideElement inputNewName = $x("//*[@id='inputNewName']");//Name textbox

    public SelenideElement buttonSaveNewName = $x("//*[@id='saveNewName']");//Display name Save button

    public SelenideElement inputName = $x("//*[@id='name']");
    public SelenideElement buttonUpdateSpeciality = $("button[id='btnUpdateSpeciality']");//Speciality Update button

    public SelenideElement buttonSaveSpeciality = $("button[id='saveSpeciality']");//Speciality Save button
    public SelenideElement inputSpectext = $x("//*[@id='spectext']");
    

    public SelenideElement buttonUpdatePrimarycare = $("button[id='btnchangepatientcare']");

    public SelenideElement selectInputNewPatient = $("select[id='inputNewPatient']");
    public ElementsCollection patientCareOptions = $$("select[id='inputNewPatient']>option");

    public SelenideElement buttonSaveNewPatient = $("button[id='saveNewPatient']");

    public SelenideElement inputPatientcare = $x("//*[@id='patientcare']");
    
    public SelenideElement buttonUpdateCommunitycare = $("button[id='btnchangecommunitycare']");

    public SelenideElement inputNewCommunityCare = $("input[id='inputNewCommunityCare']");

    public SelenideElement buttonSaveNewCommunityCare = $("button[id='saveNewCommunityCare']");

    public SelenideElement inputCommunitycare = $x("//*[@id='communitycare']");

    public SelenideElement RoleUpdatebutton = $("button[id='btnchangerole']");

    public SelenideElement inputRoleTextbox = $("input[id='inputNewRole']");

    public SelenideElement buttonSaveNewRole = $("button[id='saveNewRole']");

    public SelenideElement inputRole = $x("//*[@id='role']");

    public SelenideElement RankbuttonUpdate = $("button[id='btnchangerank']");

    public SelenideElement inputRankTextbox = $x("//*[@id='rank']");

    public SelenideElement inputDropdownRank = $("input[id='inputNewRank']");

    public SelenideElement buttonSaveNewRank = $("button[id='saveNewRank']");

    public SelenideElement ContactPhonebuttonUpdate = $("button[id='btnchangecontactphone']");

    public SelenideElement inputContactPhoneTextbox = $x("//*[@id='contactPhone']");

    public SelenideElement inputNewContactPhone = $("input[id='inputNewContactPhone']");

    public SelenideElement buttonSaveNewContactPhone = $("button[id='saveNewContactPhone']");


    public SelenideElement buttonSavePreferences = $("button[id='savePreferences']");


    public SelenideElement selectLangselect = $("select[id='langselect']");

    public ElementsCollection languageoptions = $$("select[id='langselect']>option");

    public SelenideElement inputSpec0 = $x("//*[@id='spec0']");

    public SelenideElement inputSpec1 = $x("//*[@id='spec1']");

    public SelenideElement labelInputSpec0 = $x("//label[@for='spec0']");

    public SelenideElement labelInputSpec1 = $x("//label[@for='spec1']");

    public SelenideElement selectTimezoneselect = $("select[id='timezoneselect']");

    public ElementsCollection selectTimezoneoptions = $$("select[id='timezoneselect']>option");

    public SelenideElement divAlertSuccess = $("div[id='alertSuccess']");

    public SelenideElement selectPhoneregion = $("select[id='phoneregion']");

    public ElementsCollection PhoneregionOptions = $$("select[id='phoneregion']>option");

    public SelenideElement sprintVersion = $x("/html/body/div[1]/div[3]/footer/div/div/div/span");

    public SelenideElement spanCopyrightRedZinc = $x("/html/body/div[1]/div[3]/footer/div/div/span");

    public SelenideElement spanProfile = $("html > body > div:nth-of-type(1) > ul > section > li:nth-of-type(6) > a > span");
    
    

    
  
    
    

    





    





    
    





    

    




}