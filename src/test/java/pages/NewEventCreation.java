package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

import java.util.HashMap;

public class NewEventCreation {
    Page page;
    public NewEventCreation(Page page) {
        this.page =page;
    }

    public Locator newEvent(HashMap<String, String> testData){
        Locator admin = page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Admin"));
        admin.click();
        page.getByRole(AriaRole.LINK, new Page.GetByRoleOptions().setName("Manage Events")).first().click();
        page.getByLabel("Title").fill(testData.get("title"));
        page.getByPlaceholder("Describe the event…").fill(testData.get("description"));
        page.getByLabel("Category").selectOption(testData.get("category"));
        page.locator("#venue").fill(testData.get("venue"));
        page.getByPlaceholder("e.g. Bangalore").fill(testData.get("city"));
        page.getByLabel("Event Date & Time").fill(testData.get("eventDate"));
        page.getByLabel("Total Seats").fill(testData.get("totalSeats"));
        page.getByLabel("Price ($)").fill(testData.get("price"));
        page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("+ Add Event")).click();
        return page.getByText("Event created!");

    }

}
