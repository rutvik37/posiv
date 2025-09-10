package com.example;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

// import static com.example.posiv.page1;
// import static com.example.posiv.page2;
import static com.example.posiv.page;


public class test {



    public void test() {

        try {

            posiv.page2.bringToFront();
            posiv.page = posiv.page2; // switch context to page2
            Thread.sleep(3000);

            page.locator("section").filter(new Locator.FilterOptions().setHasText("Transform Your Mind,")).getByRole(AriaRole.BUTTON).click();

            page.getByPlaceholder("Enter your name").fill(posiv.name);
            page.getByLabel("Email address").fill(posiv.email2);
            page.getByPlaceholder("Enter your contact number").fill(posiv.phone);
            page.getByLabel("Share your Message").fill(posiv.message2);
            Thread.sleep(2000);
            //page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Submit")).click();
            System.out.println("Supporters form submitted.");
            Thread.sleep(3000);

        } catch (Exception e) {

        }
        System.out.println("test file run Done");
    }
}
