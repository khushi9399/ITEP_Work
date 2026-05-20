
package com;

import java.util.Scanner;

public class Student_Database {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       Scanner sc = new Scanner(System.in);
       
       System.out.println("--------------InfoBeans Foundation----------------");
       
       System.out.println("Add new Student");
       System.out.println("Update Student");
       System.out.println("Remove Student");
       System.out.println("Search Student");
       System.out.println("View all Student");
       
       System.out.println("\nEnter a choice :");
       int choice = sc.nextInt();
       
       switch(choice){
    	   case 1:   //Add student
    		   AddStudent.add();
    	   break;
    	   case 2:   //Update student
    		   UpdateStudent.update();
    	   break;
    	   case 3:   //Delete Student
    		   RemoveStudent.delete();
    	   break;
    	   case 4:  //Search Student
    		   SearchStudent.search();
    	   break;
    	   case 5:  //View all student
    		   ViewAllStudent.listOFStudents();
    	   break;
    	   default : System.out.println("Invalid choice");
		   }
       }
	}


