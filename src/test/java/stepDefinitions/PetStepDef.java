package stepDefinitions;

import java.util.ArrayList;
import java.util.List;

import org.testng.Assert;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.builder.RequestSpecBuilder;

import static io.restassured.RestAssured.*;
import static org.testng.Assert.*;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import pet.pojo.Category;
import pet.pojo.Parent;
import pet.pojo.Tag;
import utils.ConfigReader;
import utils.PayLoadReader;

public class PetStepDef {

	static Parent pet;
	static int petId;
	static Response response;
	int success = 200;
	int waitTime = Integer.parseInt(ConfigReader.getProperty("waitTime"));
	int retries = Integer.parseInt(ConfigReader.getProperty("retries"));
	RequestSpecification spec = new RequestSpecBuilder().setBaseUri(ConfigReader.getProperty("base.uri"))
			.addHeader("accept", "application/json").addHeader("Content-Type", "application/json").build();

	@Given("User creates the payLoad")
	public void create_pet_payload() {
		pet = new Parent();
		
		petId = (int) (Math.random() * 100000);
		pet.setId(petId);

		Category ctg = new Category();
		ctg.setId(Integer.parseInt(PayLoadReader.get("categoryID")));
		ctg.setName(PayLoadReader.get("categoryName"));
		pet.setCategory(ctg);

		pet.setName(PayLoadReader.get("name"));

		List<String> list = new ArrayList<String>();
		list.add(PayLoadReader.get("photoUrls"));
		pet.setPhotoUrls(list);

		Tag tag = new Tag();
		tag.setId(Integer.parseInt(PayLoadReader.get("tagsId")));
		tag.setName(PayLoadReader.get("tagsName"));
        List<Tag> tagList = new ArrayList<>();
		tagList.add(tag);
		pet.setTags(tagList);

		pet.setStatus(PayLoadReader.get("status"));
	}

	@When("User sends a POST request to endpoint")
	public void user_send_post_request() throws InterruptedException {
		String endPoint = "/pet";
		for (int i = 0; i < retries; i++) {
			response = given().spec(spec).body(pet).when().post(endPoint);
			if (response.getStatusCode() == success) {
				break;
			} else {
				Thread.sleep(waitTime);
			}
		}
	}

	@When("User sends a GET request to endpoint")
	public void user_send_get_request() throws InterruptedException {
		getCall();
	}
	
	@When("User sends a GET request to endpoint after delete")
	public void user_send_get_request_afterDeletion() throws InterruptedException {
		String endPoint = "/pet/" + Integer.toString(pet.getId());
		for (int i = 0; i < retries; i++) {
			response = given().spec(spec).when().get(endPoint);
			if (response.getStatusCode() == 404) {
				break;
			} else {
				Thread.sleep(waitTime);
			}
		}
	}

	@When("User sends a PUT request to endpoint")
	public void user_send_put_request() throws InterruptedException {
		String endPoint = "/pet";
		for (int i = 0; i < retries; i++) {
			response = given().spec(spec).body(pet).when().put(endPoint);
			if (response.getStatusCode() == success) {
				break;
			} else {
				Thread.sleep(waitTime);
			}
		}

	}

	@When("User sends a DELETE request to endpoint")
	public void user_send_delete_request() throws InterruptedException {
		String endPoint = "/pet/" + Integer.toString(pet.getId());
		for (int i = 0; i < retries; i++) {
			response = given().spec(spec).when().delete(endPoint);
			System.out.println(response.getStatusCode());
			if (response.getStatusCode() == success) {
				break;
			} else {
				Thread.sleep(waitTime);
			}
		}

	}
	
	@When("User sends GET request to endpoint that allows only POST and PUT")
	public void user_send_get_to_post_request() throws InterruptedException {
		String endPoint = "/pet";
		for (int i = 0; i < retries; i++) {
			response = given().spec(spec).when().get(endPoint);
		}
	}

	@Given("User updates the pet name to {string}")
	public void User_updates_pet_name(String newName) {
		pet.setName(newName);
	}

	@And("User validates the response should match the updated payLoad data")
	public void the_response_should_match_updates_payload() {
		Parent actualResponse = response.as(Parent.class);
		assertEquals(actualResponse.getName(), pet.getName());
	}

	@Then("User asserts response code should be {int}")
	public void the_response_code_should_be(int expectedStatusCode) {
		Assert.assertEquals(response.getStatusCode(), expectedStatusCode, "Unexpected status code");
	}

	@And("User validates the response should match the created payLoad data")
	public void the_response_should_match_created_payload() {
		Parent actualResponse = response.as(Parent.class);

		assertEquals(actualResponse.getId(), pet.getId());
		assertEquals(actualResponse.getName(), pet.getName());
		assertEquals(actualResponse.getStatus(), pet.getStatus());
		assertEquals(actualResponse.getCategory().getId(), pet.getCategory().getId());
		assertEquals(actualResponse.getCategory().getName(), pet.getCategory().getName());
		assertEquals(actualResponse.getTags().get(0).getId(), pet.getTags().get(0).getId());
		assertEquals(actualResponse.getTags().get(0).getName(), pet.getTags().get(0).getName());
	}

	public void getCall() throws InterruptedException {
		String endPoint = "/pet/" + Integer.toString(pet.getId());
		for (int i = 0; i < retries; i++) {
			response = given().spec(spec).when().get(endPoint);
			if (response.getStatusCode() == success) {
				break;
			} else {
				Thread.sleep(waitTime);
			}
		}
	}
}
