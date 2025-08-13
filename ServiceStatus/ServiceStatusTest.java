package net.redzinc.becloud.testing.hotdeskadvancedtesting.ServiceStatus;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import net.redzinc.becloud.testing.hotdeskadvancedtesting.AccessCredentials.AccessCredentials;
import net.redzinc.becloud.testing.hotdeskadvancedtesting.login.LoginPage;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static com.codeborne.selenide.Selenide.*;
import org.openqa.selenium.edge.EdgeOptions;

    public class ServiceStatusTest {

        final LoginPage loginPage = new LoginPage();
        final ServiceStatus serviceStatus = new ServiceStatus();
        final AccessCredentials access = new AccessCredentials();

        private void doLogin() {
            open(access.loginPageUrl);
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

    //Test that the Top Header texts are available
        @Test
        public void topHeaderText() {
            open(access.loginPageUrl);
            serviceStatus.spanServiceStatus.click();
            serviceStatus.sectionClinicWelcomeTesting.should(Condition.exist);
            serviceStatus.labelClinicWelcomeTesting.shouldNotBe(Condition.empty);
        }
    //Test that the "Overall Status" section and the written texts are available
    @Test
        public void sectionOverallStatus() {
            open(access.loginPageUrl);
            serviceStatus.spanServiceStatus.click();
            serviceStatus.iDivStatus.should(Condition.exist);
            serviceStatus.spanOverallStatus.shouldNotBe(Condition.empty);
        }

        //Test that the "APIGateway" section and the written texts are available
    @Test
    public void statusAPIGateway() {
        open(access.loginPageUrl);
        serviceStatus.spanServiceStatus.click();
        serviceStatus.iDivApiGateway.should(Condition.exist);
        serviceStatus.iDivApiGateway.shouldHave(Condition.cssClass("text-success"));
        serviceStatus.spanApiGateway.shouldNotBe(Condition.empty);
        }

        //Test that the "Service Gateway" section and the written texts are available
        @Test
        public void statusServiceGateway() {
            open(access.loginPageUrl);
            serviceStatus.spanServiceStatus.click();
            serviceStatus.iDivService.should(Condition.exist);
            serviceStatus.iDivService.shouldHave(Condition.cssClass("text-success"));
            serviceStatus.spanServiceGateway.shouldNotBe(Condition.empty);
        }

        //Test that the "Update Service" section and the written texts are available
            @Test
            public void statusUpdateService() {
                open(access.loginPageUrl);
                serviceStatus.spanServiceStatus.click();
                serviceStatus.iDivUpdate.should(Condition.exist);
                serviceStatus.iDivUpdate.shouldHave(Condition.cssClass("text-success"));
                serviceStatus.spanUpdateService.shouldNotBe(Condition.empty);
            }

        //Test that the "Video Service" section and the written texts are available
                @Test
                public void statusVideoService() {
                    open(access.loginPageUrl);
                    serviceStatus.spanServiceStatus.click();
                    serviceStatus.iDivVideo.should(Condition.exist);
                    serviceStatus.iDivVideo.shouldHave(Condition.cssClass("text-success"));
                    serviceStatus.spanVideoService.shouldNotBe(Condition.empty);
                }

        //Test that the "Turn Service" section and the written texts are available
                    @Test
                    public void statusTurnService() {
                        open(access.loginPageUrl);
                        serviceStatus.spanServiceStatus.click();
                        serviceStatus.iDivTurn.should(Condition.exist);
                        serviceStatus.iDivTurn.shouldHave(Condition.cssClass("text-success"));
                        serviceStatus.spanTurnService.shouldNotBe(Condition.empty);
                    }

        //Test that the Copy Right section is available
        @Test
        public void checkCopyRightSection() {
            open(access.loginPageUrl);
            serviceStatus.spanServiceStatus.click();
            serviceStatus.spanCopyrightRedZinc.should(Condition.exist);
            serviceStatus.spanCopyrightRedZinc.shouldNotBe(Condition.empty);
        }

    }



