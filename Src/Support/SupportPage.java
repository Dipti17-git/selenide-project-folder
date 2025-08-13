package net.redzinc.becloud.testing.hotdeskadvancedtesting.Support;

import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.$;

public class SupportPage {
    public SelenideElement spanCopyrightRedZinc = $("html > body > div:nth-of-type(1) > div:nth-of-type(3) > footer > div > div > span");
    public SelenideElement labelClinicWelcomeTesting = $("label[class='rzTopLabel']");
    public SelenideElement sectionClinicWelcomeTesting = $("section[class='rzTopLabel']");
    public SelenideElement divSupportRequest = $("div[class^='card-header']");
    public SelenideElement labelIssueType = $("label[for='issuetype']");
    public SelenideElement selectIssueType = $("select[id='issuetype']");
    public SelenideElement labelMessage = $("label[for='message']");
    public SelenideElement textareaMessage = $("textarea[id='message']");
    public SelenideElement buttonSendSupportRequest = $("button[class='px-5 py-3 btn btn-primary rzshadow']");
    public SelenideElement iQuestionCircle = $("button[class='px-5 py-3 btn btn-primary rzshadow'] i[class$='fa-question-circle']");
    public SelenideElement divYourSupportRequestHas = $("div[class*='alert-success']");

    public SelenideElement spanSupport = $("html > body > div:nth-of-type(1) > ul > section > li:nth-of-type(9) > a > span");
     
    


    
    
}