package net.redzinc.becloud.testing.hotdeskadvancedtesting.TroubleshootingChecklist;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;


public class TroubleshootingChecklist {

    public SelenideElement spanCopyrightRedZinc = $("html > body > div:nth-of-type(1) > div:nth-of-type(3) > footer > div > div > span");
    public SelenideElement sectionClinicWelcomeTesting = $("section[class='rzTopLabel']");
    public SelenideElement labelClinicWelcomeTesting = $("label[class='rzTopLabel']");

    public SelenideElement divTroubleshootingChecklist = $("div[class$='h4']");
    
    public SelenideElement divTroubleshootingTools = $("div[class$='h2']");

    public SelenideElement spanForInternalUsers = $("html > body > div:nth-of-type(1) > div:nth-of-type(3) > div > div > section > div > div > div:nth-of-type(2) > ul:nth-of-type(1) > li:nth-of-type(1) > span");

    public SelenideElement ulUsersCanPerformTest = $("html > body > div:nth-of-type(1) > div:nth-of-type(3) > div > div > section > div > div > div:nth-of-type(2) > ul:nth-of-type(1) > li:nth-of-type(1) > ul");

    public SelenideElement spanForExternalUsers = $("html > body > div:nth-of-type(1) > div:nth-of-type(3) > div > div > section > div > div > div:nth-of-type(2) > ul:nth-of-type(1) > li:nth-of-type(2) > span");

    public SelenideElement ulUsersPerformSelfTest = $("html > body > div:nth-of-type(1) > div:nth-of-type(3) > div > div > section > div > div > div:nth-of-type(2) > ul:nth-of-type(1) > li:nth-of-type(2) > ul");

    public SelenideElement divUserCannotHearOthers = $("html > body > div:nth-of-type(1) > div:nth-of-type(3) > div > div > section > div > div > div:nth-of-type(2) > div:nth-of-type(2)");

    public SelenideElement ulEnsureThatTheSystem = $("html > body > div:nth-of-type(1) > div:nth-of-type(3) > div > div > section > div > div > div:nth-of-type(2) > ul:nth-of-type(2)");

    public SelenideElement divOthersCannotHearUser = $("html > body > div:nth-of-type(1) > div:nth-of-type(3) > div > div > section > div > div > div:nth-of-type(2) > div:nth-of-type(3)");

    public SelenideElement ulCheckMicrophoneButtonThe = $("html > body > div:nth-of-type(1) > div:nth-of-type(3) > div > div > section > div > div > div:nth-of-type(2) > ul:nth-of-type(3)");

    public SelenideElement ulCheckMicrophoneButtonThe2 = $("html > body > div:nth-of-type(1) > div:nth-of-type(3) > div > div > section > div > div > div:nth-of-type(2) > ul:nth-of-type(3)");

    public SelenideElement divUserCannotSeeOthers = $("html > body > div:nth-of-type(1) > div:nth-of-type(3) > div > div > section > div > div > div:nth-of-type(2) > div:nth-of-type(4)");

    public SelenideElement ulCheckWithOthersAnd = $("html > body > div:nth-of-type(1) > div:nth-of-type(3) > div > div > section > div > div > div:nth-of-type(2) > ul:nth-of-type(4)");

    public SelenideElement divOthersCannotSeeUser = $("html > body > div:nth-of-type(1) > div:nth-of-type(3) > div > div > section > div > div > div:nth-of-type(2) > div:nth-of-type(5)");

    public SelenideElement ulCheckCameraButtonThe = $("html > body > div:nth-of-type(1) > div:nth-of-type(3) > div > div > section > div > div > div:nth-of-type(2) > ul:nth-of-type(5)");

    public SelenideElement divPoorVideoAudioQuality = $("html > body > div:nth-of-type(1) > div:nth-of-type(3) > div > div > section > div > div > div:nth-of-type(2) > div:nth-of-type(6)");

    public SelenideElement ulCheckAndEnsureThat = $("html > body > div:nth-of-type(1) > div:nth-of-type(3) > div > div > section > div > div > div:nth-of-type(2) > ul:nth-of-type(6)");

    public SelenideElement divCannotConnectCall = $("html > body > div:nth-of-type(1) > div:nth-of-type(3) > div > div > section > div > div > div:nth-of-type(2) > div:nth-of-type(7)");

    public SelenideElement liCheckCallLogsFor = $("html > body > div:nth-of-type(1) > div:nth-of-type(3) > div > div > section > div > div > div:nth-of-type(2) > ul:nth-of-type(7) > li:nth-of-type(2)");

    public SelenideElement linkBack = $("a[class$='btn-link']");

    public SelenideElement divTroubleshootingChecklist2 = $("html > body > div:nth-of-type(1) > div:nth-of-type(3) > div > div > section > div > div > div:nth-of-type(2) > section:nth-of-type(3) > div:nth-of-type(2) > div:nth-of-type(1) > div > a > div > div:nth-of-type(2)");

    public SelenideElement divBlueEyeDashboard = $("div[class$='h4']");
    

}
