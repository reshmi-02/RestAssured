package api.test;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;

import api.endpoints.UserEndpoints;
import api.endpoints.UserEndpoints2;
import api.payload.UserPayload;
import io.restassured.response.Response;

public class reqres_user_test2 {
	
	UserPayload payload;
	Faker faker ;
	@BeforeClass
	public void setup() {
		
		payload = new UserPayload();
		faker= new Faker();
		
		payload.setEmail("eve.holt@reqres.in");
		
		payload.setPassword("pistol");
		
		payload.setName(faker.name().username());
		
		payload.setJob(faker.job().title());
		
	}
	
	@Test(priority = 1)
	public void getUser() {
		
		Response response = UserEndpoints2.getUser();
		
		int page = response.jsonPath().getInt("page");
		
		Assert.assertEquals(page, 1);
		Assert.assertEquals(response.statusCode(), 200);
	}
	
	
	@Test(priority = 2)
	public void createUser() {
		
		Response response = UserEndpoints2.createUser(payload.getEmail(), payload.getPassword());
	
		Assert.assertEquals(response.statusCode(), 200);
	}
	
	
	@Test(priority = 3)
	public void updateUser() {
		
		Response response = UserEndpoints2.updateUser(payload.getName(), payload.getJob());
		
		String name = response.jsonPath().getString("name");
		String job = response.jsonPath().getString("job");
		String updatedTime = response.jsonPath().getString("updatedAt");

		Assert.assertNotNull(updatedTime);
		Assert.assertEquals(name,payload.getName() );
		Assert.assertEquals(job, payload.getJob());
		Assert.assertEquals(response.statusCode(), 200);
	}
	
	@Test(priority = 4)
	public void deleteUser() {
		
		Response response = UserEndpoints2.deleteUser();
		Assert.assertEquals(response.statusCode(), 204);
	}

}
