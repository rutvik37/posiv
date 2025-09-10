// Functionality :- click on every button and redirects to every page ( 5)

package com.example;

import com.microsoft.playwright.options.AriaRole;
import static com.example.posiv.page;   // ✅ use active page directly

public class dashboard {

    public void dashboard() {
        try {
            // make sure we are in admin panel
            posiv.switchToAdmin();

            // posiv.dashboardlink.click();
            // page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Total Customers")).click();
            // Thread.sleep(1000);
            // posiv.dashboardlink.click();

            // page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Total Advertisment")).click();
            // Thread.sleep(1000);
            // posiv.dashboardlink.click();

            // page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Total Post")).click();
            // Thread.sleep(1000);
            // posiv.dashboardlink.click();

            // page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Total Earnings")).click();
            // Thread.sleep(1000);
            // posiv.dashboardlink.click();

            // page.getByRole(AriaRole.HEADING, new Page.GetByRoleOptions().setName("Total Contact Request")).click();
            // Thread.sleep(1000);
            // posiv.dashboardlink.click();

            // System.out.println("✅ 1 . Dashboard");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
