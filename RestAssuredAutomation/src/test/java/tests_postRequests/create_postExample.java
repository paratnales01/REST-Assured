package tests_postRequests;

import org.testng.annotations.Test;

import static io.restassured.RestAssured.post;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;

public class create_postExample {
	@Test
	public void create_01() {
		
		//RestAssured.get("https://reqres.in/api/users");
		
		Response response= post("https://reqres.in/api/users");
		System.out.println(response.getHeader("content-type"));
		System.out.println(response.statusCode());
		System.out.println(response.getTime());
		
	}
	public void create_02() {
		baseURI="https://reqres.in/api";
		
		String requestBody= "{\r\n"
				+ "    \"name\": \"morpheus\",\r\n"
				+ "    \"job\": \"leader\"\r\n"
				+ "}";
		given()
			.header("x-api-key", "reqres-free-v1")
			.body(requestBody)
			
		.when()
			.post("/users")
		.then() 
			.statusCode(201) //201 Created
			.log().all();
	}

}
