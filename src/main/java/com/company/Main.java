package com.company;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        EmployeeDAO empDAO = new EmployeeDAO();
        DepartmentDAO deptDAO = new DepartmentDAO();
        PerformanceDAO perfDAO = new PerformanceDAO();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== EMPLOYEE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Employee");
            System.out.println("2. View All Employees");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. View Employee with Department");
            System.out.println("6. Add Department");
            System.out.println("7. View Departments");
            System.out.println("8. Add Performance");
            System.out.println("9. View Performance");
            System.out.println("0. Exit");
            System.out.print("Choose option: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> {
                    deptDAO.showDepartments();
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Email: ");
                    String email = sc.nextLine();
                    System.out.print("Department ID: ");
                    int deptId = sc.nextInt(); sc.nextLine();
                    empDAO.addEmployee(new EmployeeModel(name,email, LocalDate.now(), deptId));
                }

                case 2 -> empDAO.getAllEmployees().forEach(System.out::println);

                case 3 -> {
                    System.out.print("Employee ID to update: ");
                    int id = sc.nextInt(); sc.nextLine();
                    EmployeeModel emp = empDAO.getEmployeeById(id);
                    if(emp==null){ System.out.println("Not found"); break; }
                    System.out.print("New Name: "); emp.setEmployeeName(sc.nextLine());
                    System.out.print("New Email: "); emp.setEmail(sc.nextLine());
                    deptDAO.showDepartments();
                    System.out.print("New Department ID: "); emp.setDepartmentId(sc.nextInt()); sc.nextLine();
                    empDAO.updateEmployee(emp);
                }

                case 4 -> {
                    System.out.print("Employee ID to delete: ");
                    int id = sc.nextInt(); sc.nextLine();
                    empDAO.deleteEmployee(id);
                }

                case 5 -> empDAO.getEmployeesWithDepartment();

                case 6 -> {
                    System.out.print("Department Name: ");
                    String deptName = sc.nextLine();
                    deptDAO.addDepartment(new Department(deptName));
                }

                case 7 -> deptDAO.showDepartments();

                case 8 -> {
                    System.out.print("Employee ID: "); int empId = sc.nextInt(); sc.nextLine();
                    System.out.print("Month: "); String month = sc.nextLine();
                    System.out.print("Score: "); int score = sc.nextInt();
                    System.out.print("Attendance %: "); int att = sc.nextInt(); sc.nextLine();
                    perfDAO.addPerformance(new Performance(empId, month, score, att));
                }

                case 9 -> perfDAO.getAllPerformances().forEach(System.out::println);

                case 0 -> { System.out.println("Exiting"); sc.close(); return; }

                default -> System.out.println("Invalid choice");
            }
        }
    }
}
