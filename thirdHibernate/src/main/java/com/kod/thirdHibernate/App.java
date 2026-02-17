package com.kod.thirdHibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        Configuration configuration = new Configuration();
        configuration.configure("hibernate.cfg.xml");
        
        SessionFactory factory = configuration.buildSessionFactory();
        Session session = factory.openSession();
        Transaction transaction = session.beginTransaction();
        
        //Check whether data is present in db if present then delete
        Student obj = session.get(Student.class, 1);
        if(obj != null) {
        	session.remove(obj);
        	System.out.println("Student deleted Successfully..");
        } else {
        	System.out.println("Student doesnot exists..");
        }
        
        transaction.commit();
        session.close();
        factory.close();
    }
}
