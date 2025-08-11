package TaskTrackr.com.TaskTrackr.DTOs;

public class ManagerLoginRequest {
	
	private String username;
	
	private String password;
	
	

	public ManagerLoginRequest() {
		super();
	}

	public ManagerLoginRequest(String username, String password) {
		super();
		this.username = username;
		this.password = password;
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}
	
	

}
