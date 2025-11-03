package model;

public class User {

	private String fullname;
	private String email;
	private String password;
	
	public User(String fname, String email, String pass) {
		// TODO Auto-generated constructor stub
		this.fullname = fname;
		this.email = email;
		this.password = pass;
	}

	public String getFullname() {
		return fullname;
	}

	public void setFullname(String fullname) {
		this.fullname = fullname;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}
	
}
