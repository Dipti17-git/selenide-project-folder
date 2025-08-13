package net.redzinc.becloud.testing.hotdeskadvancedtesting.cliniccall;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$x;

public class ClinicCallPage {
    

    public SelenideElement divYourUsualBlueEye = $x("//div[@class='col-12 alert alert-info rzshadow mt-0']");

    public SelenideElement linkFindOutMore = $x("//a[contains(@class, 'btn-link')]");

    public SelenideElement ClinicMenu = $x("//a[@href='/waitingareas']");

    public SelenideElement linkNewAppointment = $x("//a[@href='/calendar/new']");

    public SelenideElement inputSearchbox = $x("//*[@id='searchbox']");

    public SelenideElement searchIcon = $x("//span[@class='input-group-text']");

    public SelenideElement linkViewClinic = $x("//a[@href='/waitingareas/0']");

    
    
}
