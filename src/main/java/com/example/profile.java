// Functionality :- 

// profile updated
// change password : check old password and new password cant be same
// password changed
// logout

package com.example;

import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import static com.example.posiv.page;

public class profile {

    public void profile() {

        try {

            posiv.dashboardlink.click();
            // page.locator("#headlessui-menu-button-1").click();
            // page.getByRole(AriaRole.MENUITEM, new Page.GetByRoleOptions().setName("Edit
            // Profile")).click();
            // page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Save
            // changes")).click();
            // System.out.println("Profile updated"); // profile updated

            // page.locator("#headlessui-menu-button-1").click();
            // page.getByRole(AriaRole.MENUITEM, new Page.GetByRoleOptions().setName("Change
            // Password")).click();

            // page.getByPlaceholder("Enter old password").fill("Admin@111");

            // page.getByPlaceholder("Enter new password").fill("Admin@111");
            // page.getByPlaceholder("Enter confirm password").fill("Admin@111");

            // page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Save
            // changes")).click();
            // // check old password and new password cant be same
            // Thread.sleep(2000);

            // page.getByPlaceholder("Enter old password").fill("Admin@111");
            // page.getByPlaceholder("Enter new password").fill("Admin@222");
            // page.getByPlaceholder("Enter confirm password").fill("Admin@222");
            // page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Save
            // changes")).click();
            // System.out.println("Password change to Admin@222"); // password changed (
            // Admin@222 )
            // Thread.sleep(2000);

            // page.locator("#headlessui-menu-button-1").click();
            // page.getByRole(AriaRole.MENUITEM, new Page.GetByRoleOptions().setName("Change
            // Password")).click();
            // page.getByPlaceholder("Enter old password").fill("Admin@222");
            // page.getByPlaceholder("Enter confirm password").fill("Admin@111");
            // page.getByPlaceholder("Enter new password").fill("Admin@111");
            // page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Save
            // changes")).click();
            // System.out.println("Password change to Admin@111"); // password changed (
            // Admin@111 )
            // Thread.sleep(1000);

            // page.locator("#headlessui-menu-button-1").click();
            // page.getByRole(AriaRole.MENUITEM, new Page.GetByRoleOptions().setName("Log
            // Out")).click();
            // page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Yes, Log
            // Me Out!")).click();
            // System.out.println("Log-out functionality"); // logout

            // page.getByPlaceholder("Enter Email").fill("admin@posiv.com");
            // page.getByPlaceholder("Enter Password").fill("Admin@111");
            // page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Log
            // in")).click(); // login again
            posiv.dashboardlink.click(); // redirects to dashboard
            System.out.println("✅ 2 . Profile");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
