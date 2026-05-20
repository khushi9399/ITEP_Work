package com.info;

import java.util.Scanner;
import com.info.dao.DepartmentDao;
import com.info.dao.EmployeeDao;

public class App {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        DepartmentDao departmentDao = new DepartmentDao();
        EmployeeDao employeeDao = new EmployeeDao();

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Save Employee");
            System.out.println("2. Save Department with Employee");
            System.out.println("3. Fetch Employee By ID");
            System.out.println("4. Fetch All Employees");
            System.out.println("5. Fetch All Departments With Employees");
            System.out.println("6. Delete Employee");
            System.out.println("7. Delete Department");
            System.out.println("8. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {
            
                case 1:
                	employeeDao.saveEmployee();
                	break;

                case 2:
                    departmentDao.saveDepartmentWithEmployee();
                    break;

                case 3:
                    System.out.print("Enter Employee Id: ");
                    int empId = sc.nextInt();
                    employeeDao.fetchEmployeeById(empId);
                    break;

                case 4:
                    employeeDao.fetchAllEmployees();
                    break;

                case 5:
                    departmentDao.fetchAllDepartments();
                    break;

                case 6:
                    System.out.print("Enter Employee ID to delete: ");
                    int deleteEmpId = sc.nextInt();
                    employeeDao.deleteEmployee(deleteEmpId);
                    break;

                case 7:
                    System.out.print("Enter Department ID to delete: ");
                    int deleteDeptId = sc.nextInt();
                    departmentDao.deleteDepartment(deleteDeptId);
                    break;

                case 8:
                    System.out.println("Exited Successfully.");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}