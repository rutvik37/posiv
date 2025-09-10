package com.example;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import static com.example.posiv.page;
import static com.example.posiv.page2;

public class faq {

    public void faq(Page page) {

        try {

           
            
             page.navigate("https://admin.posiv.org.uk/#");

            page.getByPlaceholder("Enter Email").fill("admin@posiv.com");
            page.getByPlaceholder("Enter Password").fill("Admin@111");
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Log in")).click();  // login admin panel 

            page.waitForTimeout(2000);

            page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Dashboard")).click();

    page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("FAQ")).click();

    Thread.sleep(2000);
    page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("+ Add")).click();
    page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter your question")).click();
    
    page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter your question")).fill(posiv.question1);
    
    page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter your answer")).click();
    page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter your answer")).fill(posiv.answer1);
    page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Add").setExact(true)).click();

    System.out.println("Faq create successfully");
    Thread.sleep(2000);

    

        Page page2 = page.context().newPage();
        page2.navigate("https://posiv.org.uk/");
        Thread.sleep(2000);

    page2.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("FAQ")).click();
    Thread.sleep(2000);

page2.waitForTimeout(2000); 

Object result = page2.evaluate("() => {" +
    " const text = document.body.innerText;" +
    " return text.includes('" + posiv.question1 + "');" +
"}");

if (result instanceof Boolean) {
    System.out.println("created FAQ is present on the website.");
} else {
    System.out.println("❌ created FAQ not found on the website.");
}

Thread.sleep(2000); 
    page2.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("×")).click();
    page.bringToFront();
    page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("FAQ")).click();

    page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("dropdown trigger")).click();
    page.getByText("100").click();
    Thread.sleep(2000);
    

    String rowName = posiv.question1 + " " + posiv.answer1;

page.getByRole(
    AriaRole.ROW,
    new Page.GetByRoleOptions().setName(rowName)
).getByRole(AriaRole.BUTTON).nth(1).click();


    // page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter your question")).click();
    page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter your question")).fill(posiv.question2);
    // page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter your answer")).click();
    page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter your answer")).fill(posiv.answer2);
    page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Edit")).click();
    System.out.println("Faq updated successfully");
    Thread.sleep(2000);

   page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("FAQ")).click();
 
  boolean found = false;

int totalPages = page.getByRole(AriaRole.BUTTON).all().size();

for (int i = 1; i <= totalPages; i++) {
    
    Locator row = page.getByRole(AriaRole.ROW,
            new Page.GetByRoleOptions().setName(posiv.question2 + " " + posiv.answer2));

    if (row.count() > 0) {
        
        row.getByRole(AriaRole.BUTTON).nth(2).click();
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Yes, Delete it!")).click();
        found = true;
        break;
    } else {
        
        if (i < totalPages) {
            page.getByRole(AriaRole.BUTTON,
                    new Page.GetByRoleOptions().setName(String.valueOf(i + 1))).click();

            page.waitForTimeout(1000);
        }
    }
}

if (!found) {
    System.out.println("❌ Text 'a' not found in pagination.");
}

System.out.println(posiv.question1);
System.out.println(posiv.question2);
System.out.println(posiv.answer1);
System.out.println(posiv.answer2);
Thread.sleep(2000);
            System.out.println("✅ 7 . FAQ"); 
            return;

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

