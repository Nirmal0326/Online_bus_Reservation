package buspkg;

public class emplmodel {
	
	private int id;
	private String name;
	private String salarygrade;
	private String salary;
	private String address;
	
	
	public emplmodel(int id, String name, String salarygrade, String salary, String address) {
		super();
		this.id = id;
		this.name = name;
		this.salarygrade = salarygrade;
		this.salary = salary;
		this.address = address;
	}


	public int getId() {
		return id;
	}


	public void setId(int id) {
		this.id = id;
	}


	public String getName() {
		return name;
	}


	public void setName(String name) {
		this.name = name;
	}


	public String getSalarygrade() {
		return salarygrade;
	}


	public void setSalarygrade(String salarygrade) {
		this.salarygrade = salarygrade;
	}


	public String getSalary() {
		return salary;
	}


	public void setSalary(String salary) {
		this.salary = salary;
	}


	public String getAddress() {
		return address;
	}


	public void setAddress(String address) {
		this.address = address;
	}
	
	

}
