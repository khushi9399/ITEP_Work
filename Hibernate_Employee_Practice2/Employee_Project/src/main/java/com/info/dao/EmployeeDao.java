package com.info.dao;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.info.entity.Department;
import com.info.entity.Employee;
import com.info.util.HibernateUtil;

public class EmployeeDao {
	
	public void saveEmployee() {

	    Scanner sc = new Scanner(System.in);

	    Session session = HibernateUtil.getFactory().openSession();
	    Transaction tx = session.beginTransaction();

	    System.out.print("Enter Employee Name: ");
	    String name = sc.nextLine();

	    System.out.print("Enter Employee Age: ");
	    String age = sc.nextLine();

	    System.out.print("Enter Department ID: ");
	    int deptId = sc.nextInt();

	    Department dept = session.get(Department.class, deptId);

	    if (dept != null) {

	        Employee emp = new Employee();
	        emp.setName(name);
	        emp.setAge(age);
	        emp.setDepartment(dept);

	        session.persist(emp);

	        System.out.println("Employee Saved Successfully.");

	    } else {
	        System.out.println("Department Not Found.");
	    }

	    tx.commit();
	    session.close();
	}

    public void fetchEmployeeById(int id) {

        Session session = HibernateUtil.getFactory().openSession();

        Employee emp = session.get(Employee.class, id);

        if (emp != null) {
            System.out.println("Employee ID: " + emp.getId());
            System.out.println("Name: " + emp.getName());
            System.out.println("Age: " + emp.getAge());
            System.out.println("Department: " + emp.getDepartment().getDepartment_name());
        } else {
            System.out.println("Employee Not Found.");
        }

        session.close();
    }

    public void fetchAllEmployees() {

        Session session = HibernateUtil.getFactory().openSession();

        List<Employee> employees =
                session.createQuery("from Employee", Employee.class).list();

        for (Employee e : employees) {
            System.out.println("ID: " + e.getId());
            System.out.println("Name: " + e.getName());
            System.out.println("Age: " + e.getAge());
            System.out.println("Department: " + e.getDepartment().getDepartment_name());
            System.out.println("----------------------");
        }

        session.close();
    }

    public void deleteEmployee(int id) {

        Session session = HibernateUtil.getFactory().openSession();
        Transaction tx = session.beginTransaction();

        Employee emp = session.get(Employee.class, id);

        if (emp != null) {
            session.remove(emp);
            System.out.println("Employee Deleted Successfully.");
        } else {
            System.out.println("Employee Not Found.");
        }

        tx.commit();
        session.close();
    }
}