package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import utils.PropertiesReader;
import utils.Driver;

public class Hooks {


    @Before
    public void setUp() {
        String targetUrl = PropertiesReader.getProperty("url");
        Driver.getDriver().get(targetUrl);
    }

    @After
    public void tearDown() {
        Driver.closeDriver();
    }
}