package tests_getRequests;

import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.*;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

public class TestsEx_02 {
	@Test
	public void test_01() {
		Response response = get("https://reqres.in/api/users/2");
		System.out.println(response.getStatusCode());
		System.out.println(response.asString());
		System.out.println(response.getBody());
		System.out.println(response.getHeader("content-type"));
		System.out.println("Test Pass");
	}
	@Test
	public void test_02() {
		
		baseURI="https://reqres.in/api";
		
		given()
		.header("x-api-key", "reqres-free-v1")// passing the key
		.get("/users/2")
		.then()
		.statusCode(200)
		.body("data.first_name", equalTo("Janet"))
		.log()
		.all();
		
	}

}
