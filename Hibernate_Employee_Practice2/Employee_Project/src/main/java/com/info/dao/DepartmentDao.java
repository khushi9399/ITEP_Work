package com.info.dao;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.info.entity.Department;
import com.info.entity.Employee;
import com.info.util.HibernateUtil;

public class DepartmentDao {

    Scanner sc = new Scanner(System.in);

    public void saveDepartmentWithEmployee() {

        Session session = HibernateUtil.getFactory().openSession();
        Transaction tx = session.beginTransaction();

        System.out.print("Enter Department Name: ");
        String deptName = sc.nextLine();

        System.out.print("Enter Employee Name: ");
        String empName = sc.nextLine();

        System.out.print("Enter Employee Age: ");
        String empAge = sc.nextLine();

        Department dept = new Department();
        dept.setDepartment_name(deptName);

        Employee emp = new Employee();
        emp.setName(empName);
        emp.setAge(empAge);
        emp.setDepartment(dept);

        dept.setEmployee(Arrays.asList(emp));

        session.persist(dept);

        tx.commit();
        session.close();

        System.out.println("Saved Successfully.");
    }

    public void fetchAllDepartments() {

        Session session = HibernateUtil.getFactory().openSession();

        List<Department> departments =
                session.createQuery("from Department", Department.class).list();

        for (Department d : departments) {
            System.out.println("Department ID: " + d.getId());
            System.out.println("Department Name: " + d.getDepartment_name());

            for (Employee e : d.getEmployee()) {
                System.out.println("Employee: " + e.getName() + " Age: " + e.getAge());
            }

            System.out.println("----------------------");
        }

        session.close();
    }

    public void deleteDepartment(int id) {

        Session session = HibernateUtil.getFactory().openSession();
        Transaction tx = session.beginTransaction();

        Department dept = session.get(Department.class, id);

        if (dept != null) {
            session.remove(dept);
            System.out.println("Department Deleted Successfully.");
        } else {
            System.out.println("Department Not Found.");
        }

        tx.commit();
        session.close();
    }
}