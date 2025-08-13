package net.redzinc.becloud.testing.hotdeskadvancedtesting.ViewUser;
import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.*;

public class ViewUser {

    public SelenideElement spanCopyrightRedZinc = $("html > body > div:nth-of-type(1) > div:nth-of-type(3) > footer > div > div > span");
    public SelenideElement labelClinicWelcomeTesting = $("label[class='rzTopLabel']");
    public SelenideElement sectionClinicWelcomeTesting = $("section[class='rzTopLabel']");

    public SelenideElement divViewUsers = $("html > body > div:nth-of-type(1) > div:nth-of-type(3) > div > div > section > div > div > div:nth-of-type(2) > section:nth-of-type(5) > div:nth-of-type(2) > div:nth-of-type(1) > div > a > div > div:nth-of-type(2)");

    public SelenideElement divAccountUsers = $("div[class='col-md-6']");

    public SelenideElement inputSearchBox = $("input[aria-label='Search']");

    public SelenideElement iSearch = $("i[class$='fa-search']");

    public SelenideElement divUser = $("div[class='card-body']");

    public SelenideElement linkUser = $("div[id='baral.nilima89@gmail.com'] a");

    public SelenideElement linkBack = $("a[class$='btn-link']");
    
    
    public SelenideElement divProfile = $("div[class*='rz-border-radius-top']");

    public SelenideElement linkAnalytics = $("a[class$='py-3']");

    public SelenideElement buttonForceBtn = $("#forcebtn");

    public SelenideElement linkCallLogs = $("#call-logs-btn");

    public SelenideElement buttonLockUser = $("#lockbtn");

    public SelenideElement buttonUnlockUser = $("#unlockbtn");

    public SelenideElement divCallLogs = $("div[class$='h4']");

    public SelenideElement divAnalytics = $("div[class$='h4']");

    public SelenideElement divAreYouSureWant = $("div[class='bootbox-body']");

    public SelenideElement divPermissions = $("div[class='col-md-6']");

    public SelenideElement divBlueEyeDashboard = $("div[class$='h4']");

    public SelenideElement linkChangePermissions = $("#permissionsbtn");

    public SelenideElement buttonEditProfilePhoto = $("#btnchangephoto");



    public SelenideElement buttonClose = $("button[aria-hidden='true']");

    public SelenideElement linkBack2 = $("div[class^='card-footer'] a");

    public SelenideElement linkBack3 = $("a[class^='btn-link']");

    public SelenideElement linkBack4 = $("a[class$='btn-link']");



    public SelenideElement labelLockModalTitle = $("#lockModalTitle");

    public SelenideElement buttonCloseLockModal = $("#closeLockModal");



    public SelenideElement labelUnlockModalTitle = $("#unlockModalTitle");

    public SelenideElement buttonCloseUnlockModal = $("#closeUnlockModal");


}
