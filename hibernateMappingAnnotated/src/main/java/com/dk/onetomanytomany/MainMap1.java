package com.dk.onetomanytomany;

import java.util.Arrays;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;




public class MainMap1 {
	public static void main(String[] args) {
		Session session = null;
		Transaction ts = null;

		Laptop l1 = new Laptop();
		l1.setLid(3);
		l1.setBrand("Lenovo");
		l1.setModel("IdeaPad ");
		l1.setRam(64);
		
		Laptop l2 = new Laptop();
		l2.setLid(4);
		l2.setBrand("Dell");
		l2.setModel("XPS");
		l2.setRam(32);

		Employee e = new Employee();
		e.setId(101);
		e.setName("Madhuri");
		e.setLaptop(Arrays.asList(l1,l2));
		
		l1.setEmployee(e);//setting the employee information into Laptop
		l2.setEmployee(e);//setter for employee exists in the Laptop class
		

		SessionFactory sessionFactory = new Configuration()
				.addAnnotatedClass(com.dk.onetomanytomany.Employee.class)
				.addAnnotatedClass(com.dk.onetomanytomany.Laptop.class)
				.configure().buildSessionFactory();
		session = sessionFactory.openSession();

		ts = session.beginTransaction();
	
		
		session.persist(l1);//laptop shud save first bcoz it is parent table(having primary key)
		session.persist(l2);
		session.persist(e);//child table

		ts.commit();
		System.out.println(e);

		session.close();
		sessionFactory.close();
	}


}
