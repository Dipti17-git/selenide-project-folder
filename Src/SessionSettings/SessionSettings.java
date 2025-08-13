package net.redzinc.becloud.testing.hotdeskadvancedtesting.SessionSettings;

import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.*;

public class SessionSettings {

    public SelenideElement spanCopyrightRedZinc = $("html > body > div:nth-of-type(1) > div:nth-of-type(3) > footer > div > div > span");
    public SelenideElement labelClinicWelcomeTesting = $("label[class='rzTopLabel']");
    public SelenideElement sectionClinicWelcomeTesting = $("section[class='rzTopLabel']");
    public SelenideElement divSessionSettings = $("html > body > div:nth-of-type(1) > div:nth-of-type(3) > div > div > section > div > div > div:nth-of-type(2) > section:nth-of-type(7) > div:nth-of-type(2) > div:nth-of-type(2) > div > a > div > div:nth-of-type(2)");
    public SelenideElement labelInactivityTimeout = $("label[class^='col-4']");
    public SelenideElement spanTimeoutLabel = $("span[id='timeoutLabel']");
    public SelenideElement buttonEdit = $("button[class*='font-italic']");
    public SelenideElement labelModalTitle = $("label[id='modalTitle']");
    public SelenideElement pThisSettingStatesThe = $("html > body > div:nth-of-type(1) > div:nth-of-type(3) > div > div > section > div:nth-of-type(2) > div > div > div:nth-of-type(2) > div:nth-of-type(1) > p");
    public SelenideElement labelTimeout = $("label[class^='col-sm-12']");
    public SelenideElement selectSessionTimeoutValues = $("select[id='sessionTimeoutValues']");
    public SelenideElement buttonDisableMandatoryBtn = $("button[id='disableMandatorybtn']");
    public SelenideElement buttonCloseDisableMandatoryModal = $("button[id='closeDisableMandatoryModal']");
    public SelenideElement linkCloseSpecModal = $("a[id='closeSpecModal']");




}
