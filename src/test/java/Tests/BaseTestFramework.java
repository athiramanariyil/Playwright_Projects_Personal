package Tests;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.impl.AssertionsTimeout;
import io.qameta.allure.Allure;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

public class BaseTestFramework {
    Page page;
    Browser browser;
    @BeforeMethod
    public void basicSetup() throws IOException {
        Properties prop = new Properties();
        FileInputStream fis = new FileInputStream("C:\\Users\\DELL\\IdeaProjects\\PlayWrightJava\\src\\test\\java\\externalFiles\\GlobalProperties.properties");
        prop.load(fis);
        String bname=prop.getProperty("browser");
        System.out.println(bname);

        Playwright playwright = Playwright.create();
        if(bname.equals("chrome")) {
            // browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
            browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(true));
        }
        else if(bname.equals("firefox")){
             browser = playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(false));
        }
        page= browser.newPage();
       // AssertionsTimeout.setDefaultTimeout(10000);





    }
    @DataProvider(name="Env1")
    public Object[][] TestDataEnv1() {
        ObjectMapper obj = new ObjectMapper();
        File jsonFile = new File("src/test/java/externalFiles/Dataset_env1.json");
        List<HashMap<String, String>> dataList = obj.readValue(
                jsonFile,
                new TypeReference<List<HashMap<String, String>>>() {
                });
        Object[][] data = new Object[dataList.size()][1];
        for (int i = 0; i < dataList.size(); i++) {
            data[i][0] = dataList.get(i);
        }
        return data;
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        System.out.println("inside tearDown method");
        if (result.getStatus() == ITestResult.FAILURE) {
            try {
                if (page != null && !page.isClosed()) {

                    byte[] screenshot = page.screenshot(
                            new Page.ScreenshotOptions()
                                    .setFullPage(true)
                    );

                    Allure.addAttachment(
                            "Screenshot on Failure",
                            "image/png",
                            new ByteArrayInputStream(screenshot),
                            ".png"
                    );

                    System.out.println(
                            "Screenshot attached to Allure report"
                    );
                }
            } catch (Exception e) {
                System.out.println(
                        "Unable to capture screenshot: " + e.getMessage()
                );
               // page.close();
            }
        }
    }}