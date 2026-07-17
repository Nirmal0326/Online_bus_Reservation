package com.Manager;

public class Drivers {
	
	
	
	private int id;
	private String name;
	private String email;
	private String phone;
	private String username;
	private String password;
	private String type;
	private String salary;
	
	public Drivers(int id, String name, String email, String phone, String username, String password, String type , String salary) {

		this.id = id;
		this.name = name;
		this.email = email;
		this.phone = phone;
		this.username = username;
		this.password = password;
		this.type = type;
		this.salary = salary;
		
	}


	public int getId() {
		return id;
	}


	public String getName() {
		return name;
	}


	public String getEmail() {
		return email;
	}


	public String getPhone() {
		return phone;
	}


	public String getUsername() {
		return username;
	}


	public String getPassword() {
		return password;
	}


	public String getType() {
		return type;
	}
	public String getSalary() {
		return salary;
	}



	
	
	

	
	
	
	

}
