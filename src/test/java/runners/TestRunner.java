package runners;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class) // Bu sətir deyir ki: "Testi Cucumber ilə qaçırt"
@CucumberOptions(
        plugin = {"pretty", "html:target/cucumber-reports.html"}, // Hesabat (Report) yaradır
        features = "src/test/resources/features", // Feature fayllarının yeri
        glue = {"stepdefinitions", "hooks"},
        dryRun = false, // True etsən, testi qaçırtmaz, sadəcə əskik addım varmı deyə yoxlayar
        tags = "@login" // Feature faylında yazdığın tag (məsələn @login)
)
public class TestRunner {
}