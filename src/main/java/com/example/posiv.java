// main - file 
// contains all modules - dashboard, profile, notification, contact us, join waitlist, survey records , etc ...

// headless mode :- True

// Functionality :- open and login admin panel and open website

package com.example;

import java.util.Random;
import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;

public class posiv {

    public static Playwright playwright;
    public static Browser browser;
    public static BrowserContext context;

    public static Page page;  // active page 
    public static Page page1; // admin panel
    public static Page page2; // website

    public static Locator dashboardlink;

    public static String title = generateRandomAlphaString(5, 8);
    public static String message = generateRandomAlphaString(5, 8);

    public static String firstname = generateRandomAlphaString(4, 5);
    public static String lastname = generateRandomAlphaString(4, 5);
    public static String subject = generateRandomAlphaString(6, 9);
    public static String description = generateRandomAlphaString(10, 20);
    public static String email = generateRandomEmail();

    public static String name = generateRandomAlphaString(4, 6);
    public static String phone = String.valueOf(1000000000L + (long) (Math.random() * 9000000000L));
    public static String email2 = generateRandomEmail();
    public static String message2 = generateRandomAlphaString(6, 9);

    public static String name2 = generateRandomAlphaString(4, 6);
    public static String phone2 = String.valueOf(1000000000L + (long) (Math.random() * 9000000000L));
    public static String email3 = generateRandomEmail();
    public static String message3 = generateRandomAlphaString(6, 9);

    public static String email4 = generateRandomEmail();
    public static String email5 = generateRandomEmail();

    public static String question1 = generateRandomAlphaString(5, 8);
    public static String answer1 = generateRandomAlphaString(5, 8);
    public static String question2 = generateRandomAlphaString(5, 8);
    public static String answer2 = generateRandomAlphaString(5, 8);

    public static void main(String[] args) {

        try {
            playwright = Playwright.create();
            browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
            context = browser.newContext();

            // open admin panel as first tab
            page1 = context.newPage();
            page = page1; // default active page is admin

            page.navigate("https://admin.posiv.org.uk/#");

            posiv.dashboardlink = posiv.page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Dashboard"));

            page.getByPlaceholder("Enter Email").fill("admin@posiv.com");
            page.getByPlaceholder("Enter Password").fill("Admin@111");
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Log in")).click(); // login admin panel

            // page.waitForTimeout(2000);

            System.out.println("Login DONE");

            posiv.switchToWebsite();
            page.navigate("https://posiv.org.uk/");

            posiv.switchToAdmin();

            Thread.sleep(2000);

            // dashboard dashboard = new dashboard();
            // dashboard.dashboard(); // 1

            // profile profile = new profile();
            // profile.profile(); // 2

            // notification notification = new notification();
            // notification.notification(); // 3

            // contact_us contact_us = new contact_us();
            // contact_us.contact_us(); // 4

            // join_waitlist join_waitlist = new join_waitlist();
            // join_waitlist.join_waitlist(); // 5

            // survey_records survey_records = new survey_records();
            // survey_records.survey_records(page); // 6

            // faq faq = new faq();
            // faq.faq(page); // 7

            test test = new test();
            test.test();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ====== Helper methods to switch active page ======
    public static void switchToAdmin() {
        if (page1 != null) {
            page1.bringToFront();
            page = page1; // update active page
        }
    }

    public static void switchToWebsite() {
        if (page2 == null) {
            page2 = context.newPage();
        }
        page2.bringToFront();
        page = page2; // update active page
    }

    // ====== Utilities ======
    public static String generateRandomAlphaString(int minLen, int maxLen) { // generate random valid string function
        String alphabet = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
        Random random = new Random();
        int length = random.nextInt(maxLen - minLen + 1) + minLen;

        StringBuilder sb = new StringBuilder(length);
        for (int i = 0; i < length; i++) {
            sb.append(alphabet.charAt(random.nextInt(alphabet.length())));
        }
        return sb.toString();
    }

    public static String generateRandomEmail() {
        String alphabet = "abcdefghijklmnopqrstuvwxyz";
        String digits = "0123456789";
        Random random = new Random();

        int nameLength = random.nextInt(5) + 5;
        int domainLength = random.nextInt(5) + 3;

        StringBuilder namePart = new StringBuilder();
        for (int i = 0; i < nameLength; i++) {
            namePart.append(alphabet.charAt(random.nextInt(alphabet.length())));
            if (random.nextBoolean())
                namePart.append(digits.charAt(random.nextInt(digits.length())));
        }

        StringBuilder domainPart = new StringBuilder();
        for (int i = 0; i < domainLength; i++) {
            domainPart.append(alphabet.charAt(random.nextInt(alphabet.length())));
        }

        String[] tlds = { "com", "net", "org", "io", "co.uk" };
        String tld = tlds[random.nextInt(tlds.length)];

        return namePart.toString() + "@" + domainPart.toString() + "." + tld;
    }
}
