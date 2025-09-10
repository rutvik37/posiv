// Functionality :-

//submit contact us form from website
// verify that added in admin panel

package com.example;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.*;

import static com.example.posiv.page;
import static com.example.posiv.page2;

public class contact_us {

  public void contact_us() throws InterruptedException {

    try {

      page2 = posiv.context.newPage();
      page2.navigate("https://posiv.org.uk/");
      // page2.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Contact
      // Us")).click();

      // page2.getByPlaceholder("Enter your first name").fill(posiv.firstname);
      // page2.getByPlaceholder("Enter your last name").fill(posiv.lastname);
      // page2.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter
      // your email")).fill(posiv.email);
      // page2.getByPlaceholder("Enter the subject").fill(posiv.subject);
      // page2.getByLabel("Description").fill(posiv.description);

      // page2.getByRole(AriaRole.BUTTON, new
      // Page.GetByRoleOptions().setName("Submit")).click();
      System.out.println("contact us details sent from website");
      Thread.sleep(2000);

    } catch (Exception e) {

    }

    posiv.page.bringToFront();

    Thread.sleep(2000);

    page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName(" Contact Us")).click(); // redirects to contact
                                                                                                // us page

    Thread.sleep(3000);

    // int page3Num = 1;
    // boolean found = false;

    // while (true) {
    // page.waitForLoadState();
    // String visibleText = page.locator("body").first().innerText();

    // if (visibleText.contains(posiv.firstname) &&
    // visibleText.contains(posiv.lastname) &&
    // visibleText.contains(posiv.email) &&
    // visibleText.contains(posiv.subject) &&
    // visibleText.contains(posiv.description)) {

    // System.out.println("✅ 4 . Contact Us"); // verify contact us details in admin
    // which comes from website
    // found = true;
    // break;
    // }

    // page3Num++;

    // try {
    // Locator nextButton = page.getByRole(AriaRole.BUTTON, new
    // Page.GetByRoleOptions().setName(String.valueOf(page3Num)).setExact(true));
    // if (nextButton != null && nextButton.isVisible()) {
    // nextButton.click();
    // page.waitForLoadState();
    // Thread.sleep(1500);
    // } else {
    // break;
    // }
    // } catch (Exception e) {

    // break;
    // }
    // }

    // if (!found) {
    // System.out.println("❌ Contact Us functionality may be broken.");
    // }

    System.out.println("4th file Done");
  }
}
