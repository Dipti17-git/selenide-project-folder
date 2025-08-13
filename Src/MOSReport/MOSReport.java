package net.redzinc.becloud.testing.hotdeskadvancedtesting.MOSReport;

import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.$;

public class MOSReport {
    public SelenideElement spanCopyrightRedZinc = $("html > body > div:nth-of-type(1) > div:nth-of-type(3) > footer > div > div > span");
    public SelenideElement labelClinicWelcomeTesting = $("label[class='rzTopLabel']");
    public SelenideElement sectionClinicWelcomeTesting = $("section[class='rzTopLabel']");
    public SelenideElement divReport = $("div[class^='card-header']");
    public SelenideElement spanAverageScore = $("html > body > div:nth-of-type(1) > div:nth-of-type(3) > div > div > section > div > div > div:nth-of-type(2) > div:nth-of-type(1) > h3 > span");
    public SelenideElement pThisTheAverageScore = $("html > body > div:nth-of-type(1) > div:nth-of-type(3) > div > div > section > div > div > div:nth-of-type(2) > div:nth-of-type(2) > p");
    public SelenideElement divAccountStars = $("div[id='accountstars']");
    public SelenideElement liAverageScore = $("html > body > div:nth-of-type(1) > div:nth-of-type(3) > div > div > section > div > div > div:nth-of-type(2) > div:nth-of-type(2) > ul > li:nth-of-type(1)");
    public SelenideElement liResultGeneratedBasedScores = $("html > body > div:nth-of-type(1) > div:nth-of-type(3) > div > div > section > div > div > div:nth-of-type(2) > div:nth-of-type(2) > ul > li:nth-of-type(2) > ul > li");
    public SelenideElement spanUser = $("html > body > div:nth-of-type(1) > div:nth-of-type(3) > div > div > section > div > div > div:nth-of-type(3) > div:nth-of-type(1) > h3 > span");
    public SelenideElement divEmail = $("html > body > div:nth-of-type(1) > div:nth-of-type(3) > div > div > section > div > div > div:nth-of-type(3) > div:nth-of-type(2)");
    public SelenideElement spanStars = $("span[id='stars0']");
    public SelenideElement spanFontBold = $("span[id='avg0']");
    public SelenideElement span = $("html > body > div:nth-of-type(1) > div:nth-of-type(3) > div > div > section > div > div > div:nth-of-type(3) > div:nth-of-type(2) > ul > li:nth-of-type(1) > span:nth-of-type(4)");
    public SelenideElement linkBack = $("a[class$='btn-link']");
    public SelenideElement iStar = $("html > body > div:nth-of-type(1) > div:nth-of-type(3) > div > div > section > div > div > div:nth-of-type(3) > div:nth-of-type(2) > ul > li:nth-of-type(1) > span:nth-of-type(2) > i:nth-of-type(1)");
    public SelenideElement divBlueEyeDashboard = $("div[class='card-header text-white bg-primary font-weight-bold rz-border-radius-top h4']");

    public SelenideElement divReport2 = $("html > body > div:nth-of-type(1) > div:nth-of-type(3) > div > div > section > div > div > div:nth-of-type(2) > section:nth-of-type(4) > div:nth-of-type(2) > div:nth-of-type(5) > div > a > div > div:nth-of-type(2)");
    

}
