package net.redzinc.becloud.testing.hotdeskadvancedtesting.Logout;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.*;

// page_url = https://testing.becloud.redzinc.net/direct
public class LogoutMenuPage {
    public SelenideElement sideMenuLogoutButton = $x("/html/body/div[1]/ul/li/a");

    public SelenideElement logoutModal = $x("//div[@class='modal-dialog'][.//*[@id='exampleModalLabel']]");

    public SelenideElement logoutModalLogoutButton = $x("/html/body/div[3]/div/div/div[3]/form/button");

    public SelenideElement logoutModalCancelButton = $x("//button[@class='btn btn-primary rzshadow px-5 py-3']");

    //public SelenideElement testCallText = $x("//div[contains(@class, 'alert-info')]");

    public SelenideElement linkDropdown = $x("//*[@id='userDropdown']");

    public SelenideElement linkModalLogout = $x("//a[.//i[@class='fas fa-sign-out-alt fa-sm fa-fw mr-2 text-gray-400']]");

    public SelenideElement labelClinicWelcomeTesting = $("label");
    
    


    
}