package pg1;
import org.testng.Assert;


public class ResultTest {
	
	public static void testValidLogin() {
		Assert.assertEquals(Result.Login("admin","admin123"),"Login Successfull");
	}
	
	public static void testWrongUser() {
		Assert.assertEquals(Result.Login("user","admin123"),"Login failed");
	}
	
	public static void testWrongPassword() {
		Assert.assertEquals(Result.Login("admin","adm12"),"Login failed");
	}
	
	public static void testInvalidUser() {
		Assert.assertEquals(Result.Login(null,"admin123"),"Invalid");
	}
	
	public static void testInvalidPassword() {
		Assert.assertEquals(Result.Login("admin",null),"Invalid");
	}

}
