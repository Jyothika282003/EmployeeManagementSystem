import java.util.ArrayList;
import java.util.Scanner;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;

public class EmployeeManagementSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Store employee records
        ArrayList<Employee> employees = new ArrayList<>();


        int choice = 0;

        while (choice != 11) {

            System.out.println("\n===== EMPLOYEE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Employee");
            System.out.println("2. Update Employee");
            System.out.println("3. Delete Employee");
            System.out.println("4. Search Employee");
            System.out.println("5. Display All Employees");
            System.out.println("6. Calculate Annual Salary");
            System.out.println("7. Generate Employee Report");
            System.out.println("8. Sort Employees by Name");
            System.out.println("9. Sort Employees by Salary");
            System.out.println("10. Filter Employees by Department");
            System.out.println("11. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1: {

                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    // Check duplicate ID
                    boolean exists = false;

                    for (Employee emp : employees) {
                        if (emp.getEmployeeId() == id) {
                            exists = true;
                            break;
                        }
                    }

                    if (exists) {
                        System.out.println("Employee ID already exists!");
                        break;
                    }

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Email: ");
                    String email = sc.nextLine();

                    System.out.print("Enter Department: ");
                    String department = sc.nextLine();

                    System.out.print("Enter Designation: ");
                    String designation = sc.nextLine();

                    System.out.print("Enter Monthly Salary: ");
                    double salary = sc.nextDouble();

                    if (id <= 0 || name.isBlank() || email.isBlank()
                            || department.isBlank() || designation.isBlank()
                            || salary < 0) {

                        System.out.println("Invalid employee details!");

                    } else {

                        Employee emp = new Employee(
                            id, name, email, department,
                            designation, salary
                        );

                        employees.add(emp);

                        System.out.println("Employee added successfully!");
                    }

                    break;
                }

                case 2: {

                    System.out.print("Enter Employee ID to Update: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    Employee found = null;

                    for (Employee emp : employees) {
                        if (emp.getEmployeeId() == id) {
                            found = emp;
                            break;
                        }
                    }

                    if (found == null) {

                        System.out.println("Employee not found!");

                    } else {

                        System.out.print("Enter New Name: ");
                        String name = sc.nextLine();

                        System.out.print("Enter New Email: ");
                        String email = sc.nextLine();

                        System.out.print("Enter New Department: ");
                        String department = sc.nextLine();

                        System.out.print("Enter New Designation: ");
                        String designation = sc.nextLine();

                        System.out.print("Enter New Monthly Salary: ");
                        double salary = sc.nextDouble();

                        if (name.trim().isEmpty()
                                || email.trim().isEmpty()
                                || department.trim().isEmpty()
                                || designation.trim().isEmpty()
                                || salary < 0) {

                            System.out.println("Invalid employee details!");

                        } else {

                            found.setName(name);
                            found.setEmail(email);
                            found.setDepartment(department);
                            found.setDesignation(designation);
                            found.setMonthlySalary(salary);

                            System.out.println("Employee updated successfully!");
                        }
                    }

                    break;
                }

                case 3: {

                    System.out.print("Enter Employee ID to Delete: ");
                    int id = sc.nextInt();

                    boolean found = false;

                    Iterator<Employee> iterator = employees.iterator();

                    while (iterator.hasNext()) {

                        Employee emp = iterator.next();

                        if (emp.getEmployeeId() == id) {

                            iterator.remove();
                            found = true;
                            System.out.println("Employee deleted successfully!");
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Employee not found!");
                    }

                    break;
                }



                case 4: {

                    System.out.println("1. Search by Employee ID");
                    System.out.println("2. Search by Employee Name");
                    System.out.print("Enter your choice: ");

                    int searchChoice = sc.nextInt();
                    sc.nextLine();

                    boolean found = false;

                    if (searchChoice == 1) {

                        System.out.print("Enter Employee ID: ");
                        int id = sc.nextInt();

                        for (Employee emp : employees) {

                            if (emp.getEmployeeId() == id) {
                                emp.displayEmployeeDetails();
                                found = true;
                                break;
                            }
                        }

                    } else if (searchChoice == 2) {

                        System.out.print("Enter Employee Name: ");
                        String name = sc.nextLine();

                        for (Employee emp : employees) {

                            if (emp.getName().equalsIgnoreCase(name)) {
                                emp.displayEmployeeDetails();
                                found = true;
                            }
                        }

                    } else {

                        System.out.println("Invalid search choice!");
                        break;
                    }

                    if (!found) {
                        System.out.println("Employee not found!");
                    }

                    break;
                }


                case 5: {

                    if (employees.isEmpty()) {

                        System.out.println("No employee records available!");

                    } else {

                        System.out.println("\n===== ALL EMPLOYEE DETAILS =====");

                        for (Employee emp : employees) {
                            emp.displayEmployeeDetails();
                        }
                    }

                    break;
                }


                
                    
                case 6: {

                    System.out.print("Enter Employee ID: ");
                    int id = sc.nextInt();

                    boolean found = false;

                    for (Employee emp : employees) {

                        if (emp.getEmployeeId() == id) {

                            double annualSalary =
                                emp.calculateAnnualSalary();

                            System.out.println("Employee Name: "
                                + emp.getName());

                            System.out.println("Monthly Salary: "
                                + emp.getMonthlySalary());

                            System.out.println("Annual Salary: "
                                + annualSalary);

                            found = true;
                            break;
                        }
                    }

                    if (!found) {
                        System.out.println("Employee not found!");
                    }

                    break;
                }



                case 7: {

                    if (employees.isEmpty()) {

                        System.out.println("No employee records available!");

                    } else {

                        System.out.println("\n========== EMPLOYEE REPORT ==========");

                        for (Employee emp : employees) {

                            System.out.println("Employee ID    : "
                                + emp.getEmployeeId());

                            System.out.println("Name           : "
                                + emp.getName());

                            System.out.println("Department     : "
                                + emp.getDepartment());

                            System.out.println("Monthly Salary : "
                                + emp.getMonthlySalary());

                            System.out.println("Annual Salary  : "
                                + emp.calculateAnnualSalary());

                            System.out.println("-------------------------------------");
                        }

                        System.out.println("Total Employees: " + employees.size());
                        System.out.println("=====================================");
                    }

                    break;
                }


                case 8: {

                    if (employees.isEmpty()) {

                        System.out.println("No employee records available!");

                    } else {

                        Collections.sort(employees,
                            Comparator.comparing(Employee::getName,
                                String.CASE_INSENSITIVE_ORDER));

                        System.out.println("Employees sorted by name!");

                        for (Employee emp : employees) {
                            emp.displayEmployeeDetails();
                        }
                    }

                    break;
                }


                case 9: {

                    if (employees.isEmpty()) {

                        System.out.println("No employee records available!");

                    } else {

                        Collections.sort(employees,
                            Comparator.comparingDouble(
                                Employee::getMonthlySalary
                            ));

                        System.out.println("Employees sorted by salary!");

                        for (Employee emp : employees) {
                            emp.displayEmployeeDetails();
                        }
                    }

                    break;
                }


                case 10: {

                    System.out.print("Enter Department: ");
                    sc.nextLine();
                    String department = sc.nextLine();

                    boolean found = false;

                    for (Employee emp : employees) {

                        if (emp.getDepartment().equalsIgnoreCase(department)) {

                            emp.displayEmployeeDetails();
                            found = true;
                        }
                    }

                    if (!found) {
                        System.out.println(
                            "No employees found in this department!"
                        );
                    }

                    break;
                }

                case 11:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }
        }

        sc.close();

    }
}