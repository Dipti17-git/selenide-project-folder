package net.redzinc.becloud.testing.hotdeskadvancedtesting.cliniccall;

import com.codeborne.selenide.Condition;
import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.selenide.AllureSelenide;
import net.redzinc.becloud.testing.hotdeskadvancedtesting.pages.ParticipantInCallPage;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeOptions;

import javax.annotation.Nonnull;

import static com.codeborne.selenide.Selenide.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ClinicParticipantInCallPageTests {

    final String pageUrl = parseCallUrl(
            "https://testing.becloud.redzinc.net/call/EZHOKdkO21286"
    );
    final int loadingTestRuns = 100;
    final long maximumLoadTime = 3000L;

    final ParticipantInCallPage participantInCallPage = new ParticipantInCallPage();

    @BeforeAll
    public static void setUpAll() {
        Configuration.browser="edge";
        Configuration.browserSize = "1280x800";
        SelenideLogger.addListener("allure", new AllureSelenide());
    }

    @BeforeEach
    public void setUp() {
        // Fix the issue https://github.com/SeleniumHQ/selenium/issues/11750
        //Configuration.browserCapabilities = new ChromeOptions().addArguments("--remote-allow-origins=*","--use-fake-ui-for-media-stream");
        Configuration.browserCapabilities = new EdgeOptions().addArguments("--use-fake-ui-for-media-stream","--use-fake-device-for-media-stream");
        //open(pageUrl);
        //sleep(5000L); //let chrome get ready for video calls
    }

    @Test
    @Disabled("Should only be done manually due to requirements")
    public void loadingTest() {

        int failedCount = 0;
        int successCount = 0;

        for(var i = 0; i < loadingTestRuns; i++) {
            try {
                open("about:blank");
                enterCall(pageUrl,maximumLoadTime);

                successCount++;
            } catch (Exception e) {
                failedCount++;
                System.out.println("Exception: "+e);
            }
            System.out.println("Test "+(i+1)+" Success "+successCount+" fail "+failedCount);
        }

        assertEquals(loadingTestRuns, successCount);

    }

    public void enterCall(String callUrl, long maximumLoadTime) throws Exception {
        open(callUrl);

        sleep(maximumLoadTime);
        if(!participantInCallPage.exitCallButton.is(Condition.visible)) {
            throw new Exception("Did not load in proper time");
        }
        participantInCallPage.exitCallButton.click();

        participantInCallPage.exitCallConfirmButton.click();
    }

    private String parseCallUrl(@Nonnull String urlToParse) {
        var parts = urlToParse.split("/");
        return "https://"+parts[2]+"/call/participate/"+parts[4]+"?lang=en";
    }
}
