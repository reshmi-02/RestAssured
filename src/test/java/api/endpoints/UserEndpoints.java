package api.endpoints;

import static io.restassured.RestAssured.given;

import java.util.HashMap;

import io.restassured.response.Response;

public class UserEndpoints {
	
	public static Response getUser() {
		Response response = given()
			.header("x-api-key",Routes.token)
		.when()
			.get(Routes.get_url);
		
		return response;
	}
	
	
	public static Response createUser(String email,String password) {
		HashMap< String, String> data = new HashMap<String, String>();
		data.put("email", email);
		data.put("password", password);
		
		Response response = given()
			.header("x-api-key",Routes.token)
			.header("Content-Type","application/json")
			.body(data)
		.when()
			.post(Routes.post_url);
		
		return response;
		    
	}
	
	
	public static Response updateUser(String name,String job) {
		
		HashMap< String, String> data = new HashMap<String, String>();
		data.put("name", name);
		data.put("job", job);
		
		Response response = given()
			.header("x-api-key",Routes.token)
			.header("Content-Type","application/json")
			.body(data)
		.when()
			.put(Routes.update_url);
		
		return response;
		
	}
	
	public static Response deleteUser() {
		
		Response response = given()
				.header("x-api-key",Routes.token)
			.when()
				.delete(Routes.delete_url);
		
		return response;
	}

}
