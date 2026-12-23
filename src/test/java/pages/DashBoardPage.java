package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;

public class DashBoardPage {
    Page page;



    public DashBoardPage(Page page){
        this.page=page;
    }

    public Locator verifyDash(){

        Locator loc= page.getByRole(AriaRole.LINK,
                new Page.GetByRoleOptions().setName("Browse Events →"));
        return loc;
}


    public eventVerification verifyEvent(){
        page.getByTestId("nav-events").click();
        eventVerification check = new eventVerification(page);
        return check;

    }
}
