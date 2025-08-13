package net.redzinc.becloud.testing.hotdeskadvancedtesting.SharedClinicCalendars;
import com.codeborne.selenide.SelenideElement;
import static com.codeborne.selenide.Selenide.$;

public class SharedClinicCalendars {

    public SelenideElement spanCopyrightRedZinc = $("html > body > div:nth-of-type(1) > div:nth-of-type(3) > footer > div > div > span");
    public SelenideElement labelClinicWelcomeTesting = $("label[class='rzTopLabel']");
    public SelenideElement sectionClinicWelcomeTesting = $("section[class='rzTopLabel']");

    public SelenideElement divSharedClinicCalendars2 = $("div[class='col-md-6']");

    public SelenideElement inputSearchBox = $("input[id='searchbox']");

    public SelenideElement iSearch = $("i[class$='fa-search']");

    public SelenideElement link = $("div[id='5d371cf3-7f5c-4839-a705-3ab79a0fcc7a'] a[class='nav-link']");

    public SelenideElement linkBack = $("a[class$='btn-link']");

    public SelenideElement spanCalendarFor = $("html > body > div:nth-of-type(1) > div:nth-of-type(3) > div > div > section > div > div > div:nth-of-type(1) > span:nth-of-type(1)");

    public SelenideElement linkNewAppointment = $("a[class$='py-2']");

    public SelenideElement buttonTodaybtn = $("#todaybtn");

    public SelenideElement divCalendarview = $("#calendarview");

    public SelenideElement inputExportAppointments = $("#exportappointmentbtn");

    public SelenideElement linkBack2 = $("a[class$='btn-link']");

    public SelenideElement divSharedClinicCalendars = $("html > body > div:nth-of-type(1) > div:nth-of-type(3) > div > div > section > div > div > div:nth-of-type(2) > section:nth-of-type(6) > div:nth-of-type(2) > div:nth-of-type(2) > div > a > div > div:nth-of-type(2)");


    public SelenideElement div = $("html > body > div:nth-of-type(1) > div:nth-of-type(3) > div > div > section > div > div > div:nth-of-type(2) > section:nth-of-type(6) > div:nth-of-type(2) > div:nth-of-type(2) > div > a > div > div:nth-of-type(1)");

    public SelenideElement linkDentist = $("div[id='1c983ea5-2573-4416-af02-62353b045118'] a");

    public SelenideElement divDentistEnt = $("div[class^='card-body']");



    
}
