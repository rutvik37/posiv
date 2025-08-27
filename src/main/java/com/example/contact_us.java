// Functionality :-

//submit contact us form from website
// verify that added in admin panel

package com.example;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.*;

public class contact_us {

  public void contact_us(Page page) throws InterruptedException {

        String firstname = posiv.generateRandomAlphaString(4, 5);
        String lastname = posiv.generateRandomAlphaString(4, 5);
        String subject = posiv.generateRandomAlphaString(6, 9);
        String description = posiv.generateRandomAlphaString(10, 20);
        String email = posiv.generateRandomEmail();

        try {
          
          Page page2 = posiv.context.newPage();
    
      page2.navigate("https://posiv.org.uk/");
      page2.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Contact Us")).click();

      page2.getByPlaceholder("Enter your first name").fill(firstname);
      page2.getByPlaceholder("Enter your last name").fill(lastname);
      page2.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter your email")).fill(email);
      page2.getByPlaceholder("Enter the subject").fill(subject);
      page2.getByLabel("Description").fill(description);
      //page2.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Submit")).click();
      //System.out.println("contact us details sent from website");
      Thread.sleep(2000);

        } catch (Exception e) {
          
        }
      
      page.bringToFront();

      Thread.sleep(2000);

      page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName(" Contact Us")).click(); // redirects to contact us page
      Thread.sleep(3000);

      int page3Num = 1;
      boolean found = false;

      while (true) {
        page.waitForLoadState();
        String visibleText = page.locator("body").first().innerText();  

            if (visibleText.contains(firstname) &&
            visibleText.contains(lastname) &&
            visibleText.contains(email) &&
            visibleText.contains(subject) &&
            visibleText.contains(description)) {

          System.out.println("✅ 4 . Contact Us"); // verify contact us details in admin which comes from website 
          found = true;
          break;
        }

        page3Num++;

        try {
          Locator nextButton = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName(String.valueOf(page3Num)).setExact(true));
          if (nextButton != null && nextButton.isVisible()) {
            nextButton.click();
            page.waitForLoadState();
            Thread.sleep(1500);
          } else {
            break;
          }
        } catch (Exception e) {

          break;
        }
      }

      if (!found) {
        System.out.println("❌ Contact Us functionality may be broken.");
      }

    }
  }

