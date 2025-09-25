package stepDefinations;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class stepDefination {
	@Given("Add Place Payload")
	public void add_Place_Payload() {
		throw new cucumber.api.PendingException();
	}
    @When("user calls {string} with Post https request")
    	public void user_calls_post_https_request(String string) {
    	throw new cucumber.api.PendingException();
    }
    @Then("the api call got success with status code {int}")
	public void api_call_got_success_with_status_code(Integer int1) {
	throw new cucumber.api.PendingException();
   }
    @Then("{string} in response body is {string}")
	public void in_response_body_is(String string,String string2) {
	throw new cucumber.api.PendingException();
    }
}
