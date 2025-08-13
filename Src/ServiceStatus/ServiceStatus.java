package net.redzinc.becloud.testing.hotdeskadvancedtesting.ServiceStatus;

import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.*;

//Locators for Service status
public class ServiceStatus {
      public SelenideElement iDivApiGateway = $("i[id='divApiGateway']");
      public SelenideElement iDivService = $("i[id='divService']");
      public SelenideElement iDivUpdate = $("i[id='divUpdate']");
      public SelenideElement iDivVideo = $("i[id='divVideo']");
      public SelenideElement iDivTurn = $("i[id='divTurn']");
      public SelenideElement iDivStatus = $("i[id='divStatus']");
      public SelenideElement spanOverallStatus = $x("//span[@class='font-weight-bold ml-2']");
      public SelenideElement spanApiGateway = $x("/html/body/div[1]/div[3]/div/div/section/div[1]/div/div[2]/p[1]/span");
      public SelenideElement spanServiceGateway = $x("/html/body/div[1]/div[3]/div/div/section/div[1]/div/div[2]/p[3]/span");
      public SelenideElement spanUpdateService = $x("/html/body/div[1]/div[3]/div/div/section/div[1]/div/div[2]/p[5]/span");
      public SelenideElement spanVideoService = $x("/html/body/div[1]/div[3]/div/div/section/div[1]/div/div[2]/p[7]/span");
      public SelenideElement spanTurnService = $x("/html/body/div[1]/div[3]/div/div/section/div[1]/div/div[2]/p[9]/span");
      public SelenideElement spanCopyrightRedZinc = $("html > body > div:nth-of-type(1) > div:nth-of-type(3) > footer > div > div > span");
      public SelenideElement sectionClinicWelcomeTesting = $("section[class='rzTopLabel']");
      public SelenideElement labelClinicWelcomeTesting = $("label[class='rzTopLabel']");

      public SelenideElement spanServiceStatus = $("html > body > div:nth-of-type(1) > ul > section > li:nth-of-type(7) > a > span");


}
