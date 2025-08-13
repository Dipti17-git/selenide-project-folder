package net.redzinc.becloud.testing.hotdeskadvancedtesting.login;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.*;

// page_url = https://testing.becloud.redzinc.net/direct?lang=en
public class DirectDashboardPage {

    public SelenideElement linkDropdown = $("a[id='userDropdown']");

    public SelenideElement linkModal = $("div[class^='dropdown-menu'] a[data-toggle='modal']");

    public SelenideElement buttonSignOut = $("button[class*='btn-danger']");
}