package com.info.util;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {
  private static SessionFactory sessionFactory = null;
  public static SessionFactory getFactory() {
	  try {
		  if(sessionFactory == null)
			  sessionFactory = new Configuration().configure().buildSessionFactory();
		  System.out.println("session factory called....");
		  return sessionFactory;
	  }
	  catch(Exception e) {
		  e.printStackTrace();
		  throw new RuntimeException(e.getMessage());
	  }
  }
}
