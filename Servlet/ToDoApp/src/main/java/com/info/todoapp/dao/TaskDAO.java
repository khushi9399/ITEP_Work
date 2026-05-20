package com.info.todoapp.dao;

import java.text.SimpleDateFormat;
import java.util.Date;

import com.info.todoapp.entity.Category;
import com.info.todoapp.entity.Task;
import com.info.todoapp.util.JPAUtil;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;

public class TaskDAO {
    public static boolean save(Task task) {
    	EntityManagerFactory factory = JPAUtil.getFactory();
    	EntityTransaction transaction = null;
    	try(EntityManager manager = factory.createEntityManager();){
    		transaction = manager.getTransaction();
    		transaction.begin();
    		long date = System.currentTimeMillis();   //Gets current system time in milliseconds
    		SimpleDateFormat sd = new SimpleDateFormat("dd/MM/yyyy");   //Sets date format
    		String createdDate = sd.format(new Date(date));             //Converts system time into formatted date string
    		task.setCreatedDate(createdDate);             //Sets date in our Task object before saving
    		
    		Category category = manager.find(Category.class, task.getCategoryId());
    		task.setCategory(category);
    		
    		task.setStatus("Pending");                  //Default status is Pending
    		
    		manager.persist(task);                     //Inserts a new record into the task table
    		
    		transaction.commit();                 //Permanently saves data in DB----->Without this → data will NOT be saved
    		return true;
}
    	catch(Exception e) {
    		if(transaction != null && transaction.isActive())
    			transaction.rollback();
    		e.printStackTrace();
    		throw new RuntimeException(e.getMessage());
    	}
    }
}
