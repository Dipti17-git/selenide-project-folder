package net.redzinc.becloud.testing.hotdeskadvancedtesting.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.*;

// page_url = https://testing.becloud.redzinc.net/call/participate/inCE9LFc59259?lang=en
public class ParticipantInCallPage {

    public final SelenideElement exitCallButton = $x("//*[@id=\"exitcall\"]");
    public final SelenideElement exitCallConfirmButton = $x("//*[@id=\"page-top\"]/div[4]/div/div/div[3]/button[2]");
}