package pg1;

public class Result {
	
		public static String Login(String username,String password) {
			if(username==null || password==null) {
				return "Invalid input";
			}
			else if(username.equals("admin") && password.equals("admin123")) {
				return "Login successfull";
			}
			else {
				return "Login failed";
			}
		}

	


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(Login("admin","admin123"));

	}

}
