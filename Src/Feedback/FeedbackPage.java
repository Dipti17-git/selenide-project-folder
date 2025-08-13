package net.redzinc.becloud.testing.hotdeskadvancedtesting.Feedback;


import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.*;

public class FeedbackPage {
    public SelenideElement spanCopyrightRedZinc = $("html > body > div:nth-of-type(1) > div:nth-of-type(3) > footer > div > div > span");
    public SelenideElement divFeedback = $("div[class^='card-header']");
    public SelenideElement labelFeedback = $x("//label[@for='message']");
    public SelenideElement divFeedbackTypeGeneralComment = $("div[class^='card-title']");
    public SelenideElement labelFeedbackType = $("label[for='feedbacktype']");
    public SelenideElement labelClinicWelcomeTesting = $x("//label[@class='rzTopLabel']");
    public SelenideElement sectionClinicWelcomeTesting = $("section[class='rzTopLabel']");
    public SelenideElement textareaMessage = $x("//*[@id='message']");
    public SelenideElement buttonSendFeedback = $("button[class='px-5 py-3 btn btn-primary rzshadow']");
    public SelenideElement divThankYouForYour = $("div[class*='alert-success']");
    public SelenideElement iComment = $("i.far.fa-lg.fa-comment");
    public SelenideElement selectFeedbackType = $("select[id='feedbacktype']");

    public SelenideElement linkFeedback = $x("//a[@href='/feedback']");



    
}