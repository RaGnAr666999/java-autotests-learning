import com.codeborne.selenide.Configuration;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

import static com.codeborne.selenide.Condition.text;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class SearchTests {

    static {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-blink-features=AutomationControlled");
        options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
        options.setExperimentalOption("useAutomationExtension", false);

        Configuration.browserCapabilities = options;
        Configuration.pageLoadStrategy = "eager";
    }

    @Test
    void successfulSearchTestGoogle() {
        open("https://www.google.com/");

        $("[name=q]").setValue("selenide").pressEnter();

        $("[id=search]").shouldHave(text("selenide.org"), Duration.ofSeconds(30));
    }

    @Test
    void successfulSearchTestDuckDuckGo() {
        open("https://duckduckgo.com/");

        $("[name=q]").setValue("selenide").pressEnter();

        $("[data-testid=result]").shouldHave(text("selenide.org"), Duration.ofSeconds(30));
    }
}
