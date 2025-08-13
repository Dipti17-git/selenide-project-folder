package net.redzinc.becloud.testing.hotdeskadvancedtesting.DirectPageUI;

import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.$x;

public class DirectPage {

    public SelenideElement divRememberCheckYourMicrophone = $x("//div[contains(@class, 'alert-info')]");
    public SelenideElement linkTestCall = $x("//a[contains(@class, 'btn-sm')]");
    
    public SelenideElement linkGuidedProfile = $x("//a[@href='/profile/guided']");

    public SelenideElement divPleaseFillYourProfile = $x("//div[contains(@class, 'alert-primary')]");
    

    public SelenideElement callButton = $x("//*[@id='submit']");

    public SelenideElement clinicCallsTodayButton = $x("//*[@id='todaysClinicBtn']");

    public SelenideElement scheduleClinicCallButton = $x("//*[@id='multipartyBtn']");

    public SelenideElement calendarButton = $x("//*[@id='calendarBtn']");

    public SelenideElement smartPhoneRequirementsText = $x("//div[contains(@class, 'col-md-5')]");

    public SelenideElement spanCopyrightRedZinc = $x("/html/body/div[1]/div[3]/footer/div/div/span");

    public SelenideElement inputPatientname = $x("//*[@id='patientname1']");

    public SelenideElement inputNumberflag = $x("//*[@id='numberflag1']");

    public SelenideElement inputPatientemail = $x("//*[@id='pm1']");

    public SelenideElement addParticipantButtom = $x("//*[@id='pluspatients2']");

    public SelenideElement addParticipantTop = $x("//*[@id='pluspatients']");

    public SelenideElement showAdvancedCallOptionLink = $x("//a[@class='collapsed']");

    public SelenideElement spanDirect = $("html > body > div:nth-of-type(1) > ul > section > li:nth-of-type(2) > a > span");
    


    
    

}
