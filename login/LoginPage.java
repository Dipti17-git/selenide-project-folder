package net.redzinc.becloud.testing.hotdeskadvancedtesting.login;

import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.*;


public class LoginPage {
    public SelenideElement inputEmail = $x("//*[@id='inputEmail']");

    public SelenideElement inputPassword = $x("//*[@id='inputPassword']");

    public SelenideElement buttonSubmitbutton = $x("//*[@id='submitbutton']");

    public SelenideElement divYouHaveBeenSigned = $("div[class*='alert-success']");

    public SelenideElement image = $("img[alt='BlueEye']");

    public SelenideElement h1WelcomePleaseSign = $("h1[class^='h3']");

    public SelenideElement iSlashRevealspan = $("i[class^='far']");

    public SelenideElement labelRememberMe = $("div[class*='mb-3'] label");

    public SelenideElement inputRememberMe = $("input[type='checkbox']");

    public SelenideElement selectLocales = $("#locales");

    public SelenideElement h6Powered = $("h6");

    public SelenideElement imageRzlogosmall = $("img[alt='RedZinc']");

    public SelenideElement buttonModal = $("button[data-toggle='modal']");

    public SelenideElement h5CoockieTitle = $("#coockieTitle");


    public SelenideElement pCopyrightRedZinc = $("p[class^='mb-3']");


    public SelenideElement buttonSubmit = $("#submit");

    public SelenideElement inputEmail2 = $("#email");

    public SelenideElement linkBack = $("a");

    public SelenideElement buttonModal2 = $("button[class='btn btn-primary rzshadow']");

    public SelenideElement bodySkipContentCallEmail = $("body");

    public SelenideElement divForgotYourPassword = $("html > body > div:nth-of-type(1) > form > div:nth-of-type(5)");

    public SelenideElement divNeedAccount = $("html > body > div:nth-of-type(1) > form > div:nth-of-type(6)");



}
