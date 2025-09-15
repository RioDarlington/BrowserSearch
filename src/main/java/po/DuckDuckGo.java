package po;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import java.util.List;

public class DuckDuckGo extends DriverManager
{
    private final By SEARCH_ID_HOME = By.id("searchbox_input");
    private final By SEARCH_ID_RESULTS = By.id("search_form_input");


    private String searchString;
    WebElement searchBox;

    public void inputSearch(String input)
    {
        searchString = input;
        searchBox = webDriver.findElement(SEARCH_ID_HOME);
        searchBox.sendKeys(searchString);
        searchBox.submit();

    }

    public void validateResults()
    {
        WebElement resultsContainer = webDriver.findElement(By.cssSelector("[data-area='mainline']"));
        List<WebElement> results = resultsContainer.findElements(By.tagName("li"));
        Assert.assertFalse(results.isEmpty());
    }

    public void validateNoResults()
    {
        WebElement resultsContainer = webDriver.findElement(By.cssSelector("[data-area='mainline']"));
        List<WebElement> results = resultsContainer.findElements(By.tagName("li"));
        Assert.assertTrue(results.isEmpty());
    }


}
