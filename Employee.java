
public class Employee {
	
	 private int employeeId;
	 private String name;
	 private String email;
	 private String department;
	 private String designation;
	 private double monthlySalary;
	 
	 // Constructor
	    public Employee(int employeeId, String name, String email,
	                    String department, String designation,
	                    double monthlySalary) {

	        this.employeeId = employeeId;
	        this.name = name;
	        this.email = email;
	        this.department = department;
	        this.designation = designation;
	        this.monthlySalary = monthlySalary;
	    }
	 // Getters and Setters

	    public int getEmployeeId() {
	        return employeeId;
	    }

	    public void setEmployeeId(int employeeId) {
	        this.employeeId = employeeId;
	    }

	    public String getName() {
	        return name;
	    }

	    public void setName(String name) {
	        this.name = name;
	    }

	    public String getEmail() {
	        return email;
	    }

	    public void setEmail(String email) {
	        this.email = email;
	    }

	    public String getDepartment() {
	        return department;
	    }

	    public void setDepartment(String department) {
	        this.department = department;
	    }

	    public String getDesignation() {
	        return designation;
	    }

	    public void setDesignation(String designation) {
	        this.designation = designation;
	    }

	    public double getMonthlySalary() {
	        return monthlySalary;
	    }

	    public void setMonthlySalary(double monthlySalary) {
	        this.monthlySalary = monthlySalary;
	    }
	    
	 // Calculate Annual Salary
	    public double calculateAnnualSalary() {
	        return monthlySalary * 12;
	    }
	    

	    // Display Employee Details
	    public void displayEmployeeDetails() {

	        System.out.println("------------------------------");
	        System.out.println("Employee ID    : " + employeeId);
	        System.out.println("Name           : " + name);
	        System.out.println("Email          : " + email);
	        System.out.println("Department     : " + department);
	        System.out.println("Designation    : " + designation);
	        System.out.println("Monthly Salary : " + monthlySalary);
	        System.out.println("Annual Salary  : " + calculateAnnualSalary());
	        System.out.println("------------------------------");
	    }

}
