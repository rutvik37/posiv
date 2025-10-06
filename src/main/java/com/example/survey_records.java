package com.example;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.AriaRole;

import static com.example.posiv.page;
import static com.example.posiv.page2;

public class survey_records 
{

public void survey_records ( Page page) throws InterruptedException {

        

    //   page.navigate("https://posiv.org.uk/");
    posiv.switchToWebsite();

    System.out.println("DD");

     page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Cancel")).click();
    page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Complete Survey Form")).click();

      //page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Complete Survey Form")).click(); // supporters

    
      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter your email")).fill(""+posiv.email4);
      page.getByRole(AriaRole.RADIO, new Page.GetByRoleOptions().setName("A Yes")).check(); Thread.sleep(2000); 
      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Next")).click();
      page.getByRole(AriaRole.RADIO, new Page.GetByRoleOptions().setName("B No")).check();
      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Next")).click();
      page.getByRole(AriaRole.RADIO, new Page.GetByRoleOptions().setName("A Yes")).check();
      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Next")).click();
      page.getByRole(AriaRole.RADIO, new Page.GetByRoleOptions().setName("B No")).check(); 
      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Submit")).click();
      System.out.println("'Supporters Survey' details sent");   Thread.sleep(2000); 
        
      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Professional Survey")).click(); // directories

      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter your email")).fill(""+posiv.email5);
      page.getByRole(AriaRole.RADIO, new Page.GetByRoleOptions().setName("A Yes")).check(); Thread.sleep(2000); 
      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Next")).click();
      page.getByRole(AriaRole.RADIO, new Page.GetByRoleOptions().setName("£1000")).check();
      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Next")).click();
      page.getByRole(AriaRole.RADIO, new Page.GetByRoleOptions().setName("A Yes")).check(); 
      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Submit")).click();  
      System.out.println("'Professional Survey' details sent");   Thread.sleep(2000); 

            // try (Playwright playwright = Playwright.create()) {
            //   Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));

            // BrowserContext context = browser.newContext();
            // Page adminpage2 = context.newPage(); 
      
            // adminpage2.navigate("https://admin.posiv.org.uk/#");
            posiv.switchToAdmin();

            page.getByPlaceholder("Enter Email").fill("admin@posiv.com");
            page.getByPlaceholder("Enter Password").fill("Admin@111");
            page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Log in")).click();

            Thread.sleep(2000);

            page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName(" Survey Records")).click(); Thread.sleep(2000);

        boolean isSupportersSurveyCorrect = false;
        boolean isProfessionalSurveyCorrect = false;

if (page.content().contains(posiv.email4)) {
    System.out.println("'Supporters Survey' details found");
    isSupportersSurveyCorrect = true;
} else {
    System.out.println("❌ Supporters Survey details Not found");
}

page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName(" Survey Records")).click(); 
Thread.sleep(1000);

page.getByLabel("Filter by:").selectOption("Directories");
Thread.sleep(2000);

if (page.content().contains(posiv.email5)) {
    System.out.println("'Professional Survey' details found");
    isProfessionalSurveyCorrect = true;
} else {
    System.out.println("❌ Professional Survey details Not found");
}

if (isSupportersSurveyCorrect && isProfessionalSurveyCorrect) {
    System.out.println("✅ 6 . Survey_records");
}

    }
  }


