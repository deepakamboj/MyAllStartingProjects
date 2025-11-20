package com.dk.manytomany;

import java.util.Arrays;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class MainMap2 {
	public static void main(String[] args) {
		Session session = null;
		Transaction ts = null;

		Laptop l1 = new Laptop();
		Laptop l2 = new Laptop();
		Laptop l3 = new Laptop();
		Employee e1 = new Employee();
		Employee e2 = new Employee();
		Employee e3 = new Employee();
		
		l1.setLid(1);
		l1.setBrand("Lenovo");
		l1.setModel("IdeaPad ");
		l1.setRam(16);
		l1.setEmployees(Arrays.asList(e2,e3));//setting the employee information into Laptop
						
		l2.setLid(2);
		l2.setBrand("Apple");
		l2.setModel("Macbook");
		l2.setRam(32);
		l2.setEmployees(Arrays.asList(e1));
				
		l3.setLid(3);
		l3.setBrand("Dell");
		l3.setModel("XPS");
		l3.setRam(32);
		l3.setEmployees(Arrays.asList(e1,e2));
		
		e1.setId(101);
		e1.setName("Madhuri");
		e1.setLaptop(Arrays.asList(l2,l3));
				
		e2.setId(102);
		e2.setName("Abhay");
		e2.setLaptop(Arrays.asList(l1,l3));
				
		e3.setId(103);
		e3.setName("Anurag");
		e3.setLaptop(Arrays.asList(l1));
			
		SessionFactory sessionFactory = new Configuration()
				.addAnnotatedClass(com.dk.manytomany.Employee.class)
				.addAnnotatedClass(com.dk.manytomany.Laptop.class)
				.configure().buildSessionFactory();
		session = sessionFactory.openSession();

		ts = session.beginTransaction();
	
		//We have to persist all the objects
		session.persist(l1);
		session.persist(l2);
		session.persist(l3);
		session.persist(e1);
		session.persist(e2);
		session.persist(e3);
		ts.commit();
		Employee e4 = session.get(Employee.class,102);
		System.out.println(e4);

		session.close();
		sessionFactory.close();
	}


}

