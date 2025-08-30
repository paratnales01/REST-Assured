package tests_getRequests;

import org.testng.annotations.Test;

import io.restassured.response.Response;

import static io.restassured.RestAssured.get;
import static io.restassured.RestAssured.*;

public class SingleUserNotFound_404 {
	@Test
	public void test_1(){
		
		//RestAssured.get("https://reqres.in/api/users/23");
		Response response=get("https://reqres.in/api/users/23");
		 
		// Print status code
        System.out.println("Status Code: " + response.getStatusCode());

        // Print body as String
        System.out.println("Response Body: " + response.getBody().asString());

        // Print content type header
        System.out.println("Content-Type: " + response.getHeader("Content-Type"));
		
	}
	@Test
	public void test_2() {
		baseURI="https://reqres.in/api";
		given()
		.header("x-api-key", "reqres-free-v1")
		.get("/users/23")
		.then()
		.statusCode(404)
		//.body()
		.log().all();
		
	}

}
