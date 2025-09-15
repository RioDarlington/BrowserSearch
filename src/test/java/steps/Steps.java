package steps;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import po.DriverManager;
import po.DuckDuckGo;
import po.Google;
import po.Yandex;

import static utils.Log.log;



public class Steps
{
    DriverManager driverManager;
    DuckDuckGo duckDuckGo = new DuckDuckGo();
    Google google = new Google();
    Yandex yandex = new Yandex();



    @Given("i have opened a browser")
    public void iHaveOpenedABrowser()
    {
        log("I have opened a browser");
        driverManager = new DriverManager();
    }

    //////////////////////////////
    ///////// DuckDuckGo /////////
    //////////////////////////////

    @When("i navigate to {string}")
    public void iNavigateToURL(String url)
    {
        log("i navigate to the URL");
        driverManager.get(url);
    }

    @Given("i search duckduckgo for")
    public void iSearchDuckDuckGoFor(String input)
    {
        duckDuckGo.inputSearch(input);
    }


    @Then("i should see duckduckgo results")
    public void iShouldSeeDuckDuckGoResults()
    {
        duckDuckGo.validateResults();
    }

    @Then("i should not see results")
    public void iShouldNotSeeDuckDuckGoResults()
    {
        duckDuckGo.validateNoResults();
    }

    //////////////////////////////
    /////////// Google ///////////
    //////////////////////////////

    @Given("i search google for")
    public void iSearchGoogleFor(String input)
    {
        google.inputSearch(input);
    }


    @Then("i should see google results")
    public void iShouldSeeGoogleResults()
    {
        google.validateResults();
    }

    @Then("i should not see results")
    public void iShouldNotSeeGoogleResults()
    {
        google.validateNoResults();
    }

    //////////////////////////////
    /////////// Yandex ///////////
    //////////////////////////////

    @Given("i search yandex for")
    public void iSearchYandexFor(String input)
    {
        yandex.inputSearch(input);
    }


    @Then("i should see yandex results")
    public void iShouldSeeYandexResults()
    {
        yandex.validateResults();
    }

    @Then("i should not see results")
    public void iShouldNotSeeYandexResults()
    {
        yandex.validateNoResults();
    }

}










