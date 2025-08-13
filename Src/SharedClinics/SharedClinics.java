package net.redzinc.becloud.testing.hotdeskadvancedtesting.SharedClinics;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;

public class SharedClinics {
    
    public SelenideElement spanCopyrightRedZinc = $("html > body > div:nth-of-type(1) > div:nth-of-type(3) > footer > div > div > span");
    public SelenideElement sectionClinicWelcomeTesting = $("section[class='rzTopLabel']");
    public SelenideElement labelClinicWelcomeTesting = $("label[class='rzTopLabel']");
    public SelenideElement divSharedClinics = $("div[class='col-md-6']");
    public SelenideElement inputSearchBox = $("input[id='searchbox']");
    public SelenideElement iSearch = $("i[class$='fa-search']");
    public SelenideElement spanNewSharedClinic = $("a[class*='btn-primary'] span");
    public SelenideElement linkNewSharedClinic = $("a[class*='btn-primary']");
    public SelenideElement divNewSharedClinic = $("div[class^='card-header']");
    public SelenideElement labelClinicName = $("label[for='areaName']");
    public SelenideElement labelUserGroup = $("label[for='departmentBinding']");
    public SelenideElement selectDepartmentBinding = $("select[id='departmentBinding']");
    public SelenideElement labelClinicLink = $("label[for='areaLink']");
    public SelenideElement divClinic = $("div[id='5d371cf3-7f5c-4839-a705-3ab79a0fcc7a']");
    public SelenideElement linkClinic = $("div[id='5d371cf3-7f5c-4839-a705-3ab79a0fcc7a'] a[class='nav-link']");
    public SelenideElement linkBack = $("a[class$='btn-link']");
    public SelenideElement divBlueEyeDashboard = $("div[class='card-header text-white bg-primary font-weight-bold rz-border-radius-top h4']");
    public SelenideElement divViewSharedClinic = $("div[class^='card-header']");
    public SelenideElement labelClinicName2 = $("label[for='areaName']");
    public SelenideElement inputAreaName = $("input[id='areaName']");
    public SelenideElement labelUserGroup2 = $("label[for='departmentBinding']");
    public SelenideElement selectDepartmentBinding2 = $("select[id='departmentBinding']");
    public SelenideElement labelClinicLink2 = $("label[for='areaLink']");
    public SelenideElement linkArea = $("a[id='areaLink']");
    public SelenideElement labelAccessList = $("label[for='areaAccess']");
    public SelenideElement inputAreaAccess = $("input[id='areaAccess']");
    public SelenideElement buttonChangeAccessList = $("button[id='btn-changeAccessList']");
    public SelenideElement labelCurrentStatus = $("label[for='areaStatus']");
    public SelenideElement inputAreaStatus = $("input[id='areaStatus']");
    public SelenideElement linkBack2 = $("a[class$='btn-link']");
    public SelenideElement buttonLockClinic = $("button[id='lockbtn']");
    public SelenideElement buttonCreateWaitingArea = $("button[id='btn-createWaitingArea']");
    public SelenideElement buttonUnlockClinic = $("button[id='unlockbtn']");
    public SelenideElement h5BlueEye = $("html > body > div:nth-of-type(5) > div > div > div:nth-of-type(1) > h5");
    public SelenideElement buttonClose = $("button[class$='btn-close']");
    public SelenideElement divAreYouSureWant = $("div[class='bootbox-body']");
    public SelenideElement buttonCancel = $("button[class$='bootbox-cancel']");
    public SelenideElement buttonLockClinic2 = $("button[class$='bootbox-accept']");
    public SelenideElement divAreYouSureWant2 = $("div[class='bootbox-body']");
    public SelenideElement buttonUnlockClinic2 = $("button[class$='bootbox-accept']");
    public SelenideElement buttonUnlockClinic3 = $("button[id='unlockbtn']");
    public SelenideElement linkChangeAccessList = $("a[id='btn-changeAccessList']");
    public SelenideElement labelModalTitle = $("label[id='modalTitle']");
    public SelenideElement inputUser = $("input[id='user6dc966a7-d9a3-44c8-8b25-523e1d86406f']");
    public SelenideElement buttonUserListingSave = $("button[id='btn-userListingSave']");
    public SelenideElement buttonCreateWaitingArea2 = $("button[id='btn-createWaitingArea']");
    public SelenideElement divCreatedMessage = $("div[id='createdMessage']");
    public SelenideElement divClinicLinkSettings = $("div[class*='text-white']");

    public SelenideElement divCreatingMessage = $("div[id='creatingMessage']");

    public SelenideElement pNameAlreadyUsePlease = $("p[class^='text-danger']");

    public SelenideElement linkChangeAccessList2 = $("a[id='btn-changeAccessList']");

    public SelenideElement createdOKButton = $("body > div.bootbox.modal.fade.show > div > div > div.modal-footer > button.btn.btn-primary.reloadbtn");

    public SelenideElement createResultText = $("body > div.bootbox.modal.fade.show > div > div > div.modal-body > div > p");

    public SelenideElement divSharedClinics2 = $("html > body > div:nth-of-type(1) > div:nth-of-type(3) > div > div > section > div > div > div:nth-of-type(2) > section:nth-of-type(6) > div:nth-of-type(2) > div:nth-of-type(1) > div > a > div > div:nth-of-type(2)");
     
    
}
