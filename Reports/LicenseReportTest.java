package net.redzinc.becloud.testing.hotdeskadvancedtesting.Reports;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import net.redzinc.becloud.testing.hotdeskadvancedtesting.AccessCredentials.AccessCredentials;
import net.redzinc.becloud.testing.hotdeskadvancedtesting.login.LoginPage;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.edge.EdgeOptions;

import static com.codeborne.selenide.Selenide.open;

public class LicenseReportTest {
    final LoginPage loginPage = new LoginPage();
    final LicenseReport licenseReport = new LicenseReport();
    final AccessCredentials access = new AccessCredentials();

    private void doLogin() {
        open(access.loginPageUrl);
        //Enter username and password
        if (loginPage.inputEmail.exists()) {
            loginPage.inputEmail.sendKeys(access.accountManagerUsername);
            loginPage.inputPassword.sendKeys(access.accountManagerPassword);
            //press login button
            loginPage.buttonSubmitbutton.click();
        }
    }
    @BeforeAll
    public static void setUpAll() {
        Configuration.browser = "edge";
        Configuration.browserSize = "1280x800";
        SelenideLogger.addListener("allure", new AllureSelenide());
    }

    @BeforeEach
    public void setUp() {
        Configuration.browserCapabilities = new EdgeOptions().addArguments("--remote-allow-origins=*");
        doLogin();
    }

    //Tests the Top Header texts are available
    @Test
    public void topHeaderText() {
        open(access.loginPageUrl);
        licenseReport.divReports.click();
        licenseReport.sectionClinicWelcomeTesting.should(Condition.exist);
        licenseReport.labelClinicWelcomeTesting.shouldNotBe(Condition.empty);
    }

    //Tests the License Usage Report section is available
    @Test
    public void licenseUsageReportSection() {
        open(access.loginPageUrl);
        licenseReport.divReports.click();
        licenseReport.divLicenseUsageReport.click();
        licenseReport.divLicenseUsageReport2
                .should(Condition.exist)
                .shouldNotBe(Condition.empty);

    }
    //Tests the "License usage is available for download" Text is available
    @Test
    public void licenseUsageReportText() {
        open(access.loginPageUrl);
        licenseReport.divReports.click();
        licenseReport.divLicenseUsageReport.click();
        licenseReport.divYourCurrentLicenseUsage
                .should(Condition.exist)
                .shouldNotBe(Condition.empty);

    }

    //Tests the File Type section  is available
    @Test
    public void fileTypeSection() {
        open(access.loginPageUrl);
        licenseReport.divReports.click();
        licenseReport.divLicenseUsageReport.click();
        licenseReport.labelFileType
                .should(Condition.exist)
                .shouldNotBe(Condition.empty);
    }

    //Tests the File Type dropdown  is available with PDF , CSV and Excel options
    @Test
    public void fileTypes() {
        open(access.loginPageUrl);
        licenseReport.divReports.click();
        licenseReport.divLicenseUsageReport.click();
        licenseReport.selectReportType
                .should(Condition.exist)
                .shouldBe(Condition.enabled);
        licenseReport.selectReportType.click();
        licenseReport.option.should(Condition.exist);
        licenseReport.option2.should(Condition.exist);
        licenseReport.optionExcel.should(Condition.exist);

        licenseReport.buttonGenerate
                .should(Condition.exist)
                .shouldBe(Condition.enabled);
    }
    //Tests the Retrieve button functionality
    @Test
    public void buttonRetrieveFunctionality() {

        open(access.loginPageUrl);
        licenseReport.divReports.click();
        licenseReport.divLicenseUsageReport.click();
        licenseReport.selectReportType.click();
        licenseReport.option2.click();
        licenseReport.buttonGenerate
                .should(Condition.exist)
                .shouldBe(Condition.enabled);
        licenseReport.buttonGenerate.click();
       licenseReport.spanExplainDownload.should(Condition.appear);
    }


    //Tests the PDF format file download functionality
    @Test
    public void fileDownloadCSVFormat() {

        open(access.loginPageUrl);
        licenseReport.divReports.click();
        licenseReport.divLicenseUsageReport.click();
        licenseReport.selectReportType.click();
        licenseReport.option.click();
        licenseReport.buttonGenerate.click();
        licenseReport.labelModalTitle.should(Condition.exist);
        licenseReport.linkDownload.should(Condition.exist).should(Condition.enabled);
        licenseReport.buttonCloseDownloadModal.should(Condition.exist);
        licenseReport.linkDownload.click();
        licenseReport.buttonCloseDownloadModal.click();
        licenseReport.divLicenseUsageReport2
                .should(Condition.exist);

    }

    //Tests the PDF format file download functionality
    @Test
    public void fileDownloadPDFFormat() {

        open(access.loginPageUrl);
        licenseReport.divReports.click();
        licenseReport.divLicenseUsageReport.click();
        licenseReport.selectReportType.click();
        licenseReport.option2.click();
        licenseReport.buttonGenerate.click();
        licenseReport.labelModalTitle.should(Condition.exist);
        licenseReport.linkDownload.should(Condition.exist).should(Condition.enabled);
        licenseReport.buttonCloseDownloadModal.should(Condition.exist);
        licenseReport.linkDownload.click();
        licenseReport.buttonCloseDownloadModal.click();
        licenseReport.divLicenseUsageReport2
                .should(Condition.exist);

    }


    //Test that the Copy Right section is available
    @Test
    public void copyRightSection() {
        open(access.loginPageUrl);
        licenseReport.divReports.click();
        licenseReport.divLicenseUsageReport.click();
        licenseReport.spanCopyrightRedZinc.should(Condition.exist);
        licenseReport.spanCopyrightRedZinc.shouldNotBe(Condition.empty);
    }


}
