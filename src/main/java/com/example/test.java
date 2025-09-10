package com.example;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Page.GetByRoleOptions;   // ✅ FIX import added
import com.microsoft.playwright.options.AriaRole;

import static com.example.posiv.page1;
import static com.example.posiv.page2;
import static com.example.posiv.page;

public class test {

    public void test() throws InterruptedException {

        try {
            // switch to website
            // posiv.page2.bringToFront();
            // posiv.page = posiv.page2; // switch context to page2
            posiv.switchToWebsite();
            Thread.sleep(3000);

            // Example – supporter form (website)
            // page.locator("section").filter(new Locator.FilterOptions().setHasText("Transform Your Mind,"))
            //         .getByRole(AriaRole.BUTTON).click();
            //
            // page.getByPlaceholder("Enter your name").fill(posiv.name);
            // page.getByLabel("Email address").fill(posiv.email2);
            // page.getByPlaceholder("Enter your contact number").fill(posiv.phone);
            // page.getByLabel("Share your Message").fill(posiv.message2);
            // Thread.sleep(2000);
            // page.getByRole(AriaRole.BUTTON, new GetByRoleOptions().setName("Cancel")).click();  // ✅ FIX
            // System.out.println("Supporters form submitted.");
            // Thread.sleep(3000);

            // Example – directories form (website)
            // page.locator("section").filter(new Locator.FilterOptions().setHasText("Transform Your Mind,"))
            //         .getByRole(AriaRole.BUTTON).click();
            // page.getByLabel("Role").selectOption("directories");
            // page.getByPlaceholder("Enter your name").fill(posiv.name2);
            // page.getByLabel("Email address").fill(posiv.email3);
            // page.getByPlaceholder("Enter your contact number").fill(posiv.phone2);
            // page.getByLabel("Share your Message").fill(posiv.message3);
            // Thread.sleep(2000);
            // page.getByRole(AriaRole.BUTTON, new GetByRoleOptions().setName("Cancel")).click();  // ✅ FIX
            // System.out.println("Directories form submitted.");
            // Thread.sleep(3000);

                // switch back to admin panel
                // posiv.page1.bringToFront();
                // posiv.page = posiv.page1; // reset context to admin
                posiv.switchToAdmin();
                Thread.sleep(4000);

        } catch (Exception e) {
            e.printStackTrace();
        }

       

        System.out.println("test file run Done");
    }
}
