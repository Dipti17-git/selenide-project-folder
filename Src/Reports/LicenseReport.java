package net.redzinc.becloud.testing.hotdeskadvancedtesting.Reports;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;

public class LicenseReport {

    public SelenideElement spanCopyrightRedZinc = $("html > body > div:nth-of-type(1) > div:nth-of-type(3) > footer > div > div > span");
    public SelenideElement labelClinicWelcomeTesting = $("label[class='rzTopLabel']");
    public SelenideElement sectionClinicWelcomeTesting = $("section[class='rzTopLabel']");

    public SelenideElement divReports = $("html > body > div:nth-of-type(1) > div:nth-of-type(3) > div > div > section > div > div > div:nth-of-type(2) > section:nth-of-type(4) > div:nth-of-type(2) > div:nth-of-type(2) > div > a > div > div:nth-of-type(2)");

    public SelenideElement divLicenseUsageReport = $("html > body > div:nth-of-type(1) > div:nth-of-type(3) > div > div > section > div > div > div:nth-of-type(2) > div > div:nth-of-type(6) > div > a > div > div:nth-of-type(2)");

    public SelenideElement divYourCurrentLicenseUsage = $("html > body > div:nth-of-type(1) > div:nth-of-type(3) > div > div > section > div:nth-of-type(1) > div > div:nth-of-type(2) > div:nth-of-type(1) > div:nth-of-type(1)");

    public SelenideElement labelFileType = $("label[for='reportType']");

    public SelenideElement selectReportType = $("#reportType");

    public SelenideElement option = $("option[value='csv']");

    public SelenideElement option2 = $("option[value='pdf']");

    public SelenideElement optionExcel = $("option[value='xlsx']");

    public SelenideElement buttonGenerate = $("#btnGenerate");

    public SelenideElement linkBack = $("a[class$='btn-link']");

    public SelenideElement divLicenseUsageReport2 = $("div[class*='rz-border-radius-top']");

    public SelenideElement labelModalTitle = $("#modalTitle");

    public SelenideElement linkDownload = $("#downloadBtn");

    public SelenideElement buttonCloseDownloadModal = $("#closeDownloadModal");

    public SelenideElement spanExplainDownload = $("#explainDownload");
    
}
