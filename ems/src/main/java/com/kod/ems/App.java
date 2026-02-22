package com.kod.ems;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 *
 */
public class App 
{
	static SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
	static Scanner sc = new Scanner(System.in);
	static boolean stop = false ;
    public static void main( String[] args )
    {
    	System.out.println("WELCOME TO EMPLOYEE MANAGEMENT SYSTEM..");
		while (true) {
			System.out.println("PRESS 1 -> ADD Employee");
			System.out.println("PRESS 2 -> GET Employee");
			System.out.println("PRESS 3 -> DELETE Employee");
			System.out.println("PRESS 4 -> UPDATE Employee");
			System.out.println("PRESS Other -> EXIT");
			int ch = sc.nextInt();
			switch (ch) {
			case 1:
				addEmployee();
				break;
			case 2:
				getEmployee();
				break;
			case 3:
				deleteEmployee();
				break;
			case 4:
				updateEmployee();
				break;
			default:
				System.out.println("THANKS FOR USING OUR SERVICE.");
//			stop = true;
//				break;
				factory.close();
				sc.close();
				return;
			}
//			if(stop) {
//				break;
//			} else {
//				continue;
//			}
		}
//		factory.close();
    
    }
    
    public static void addEmployee() {
    	Session session = factory.openSession();
    	Transaction transaction = session.beginTransaction();
    	System.out.println("Enter employee name, salary, email:- ");
    	Employee employee = new Employee(sc.next(), sc.nextInt(), sc.next());
    	session.persist(employee);
    	transaction.commit();
    	session.close();
    	
    }
    
    public static void getEmployee() {
    	Session session = factory.openSession();
    	Transaction transaction = session.beginTransaction();
    	System.out.println("Enter Employee Id:- ");
    	int id = sc.nextInt();
    	Employee obj = session.get(Employee.class, id);
    	if(obj != null) {
    		System.out.println(obj);
    	} else {
    		System.out.println("Employee with id: " + id + " doesnot exist please try again..");
    	}
    	transaction.commit();
    	session.close();
    }
    
    public static void deleteEmployee() {
    	Session session = factory.openSession();
    	Transaction transaction = session.beginTransaction();
    	System.out.println("Enter Employee Id:- ");
    	int id = sc.nextInt();
    	Employee obj = session.get(Employee.class, id);
    	if(obj != null) {
    		session.remove(obj);
    		System.out.println("Employee with id: " + id + " deleted successfully.");
    	} else {
    		System.out.println("Employee with id: " + id + " doesnot exist please try again..");
    	}
    	transaction.commit();
    	session.close();
    }
    
    public static void updateEmployee() {
    	Session session = factory.openSession();
    	Transaction transaction = session.beginTransaction();
    	System.out.println("Enter Employee Id:- ");
    	int id = sc.nextInt();
    	Employee obj = session.get(Employee.class, id);
    	if(obj != null) {
    		System.out.println("Enter new name, salary and email:- ");
    		obj.setName(sc.next());
    		obj.setSalary(sc.nextInt());
    		obj.setEmail(sc.next());
    		session.persist(obj);
    		
    		System.out.println("Employee updated Successfully..");
    		
    	} else {
    		System.out.println("Employee with id: " + id + " doesnot exist please try again..");
    	}
    	transaction.commit();
    	session.close();
    }
}
