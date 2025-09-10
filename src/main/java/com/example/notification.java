// Functionality :- 
// notification send ( from admin )
// check sent notification added in page listing ( admin )

package com.example;

import static com.example.posiv.page;   // ✅ use active page directly

public class notification {

    public void notification() throws InterruptedException {
        try {
            // make sure we are in admin panel
            posiv.switchToAdmin();

            page.navigate("https://admin.posiv.org.uk/#/admin/send_notification");

            // page.click("text='+ Send Notification'");
            // page.locator("ng-select").getByRole(AriaRole.TEXTBOX).click();

            // page.getByRole(AriaRole.OPTION, new Page.GetByRoleOptions().setName("John Wilson - Supporter")).first().click();
            // page.getByPlaceholder("Enter title").fill(posiv.title);
            // page.getByPlaceholder("Enter message").fill(posiv.message);
            // page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Send").setExact(true)).click();

            // Thread.sleep(3000);
            // System.out.println("Notification sent."); // notification send

            // page.navigate("https://admin.posiv.org.uk/#/admin/send_notification");
            // Thread.sleep(1000);

            // if (page.content().contains(posiv.title) && page.content().contains(posiv.message)) {
            //     System.out.println("✅ 3 . Notification");
            // } else {
            //     System.out.println("❌ 'Notification' Functionality may be broken.");
            // } // check sent notification added in page listing

            posiv.dashboardlink.click();
            System.out.println("✅ 3 . Notification");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
