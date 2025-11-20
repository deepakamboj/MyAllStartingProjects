package com.dk.onetoone;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class MainMap {
	public static void main(String[] args) {
		Session session = null;
		Transaction ts = null;

		Laptop l1 = new Laptop();
		l1.setLid(1);
		l1.setBrand("Asus");
		l1.setModel("Rog");
		l1.setRam(16);

		EmployeeMap e = new EmployeeMap();
		e.setId(101);
		e.setName("Digvijay");
		e.setLaptop(l1);

		SessionFactory sessionFactory = new Configuration()
				.addAnnotatedClass(com.dk.onetoone.EmployeeMap.class)
				.addAnnotatedClass(com.dk.onetoone.Laptop.class)
				.configure().buildSessionFactory();
		session = sessionFactory.openSession();

		ts = session.beginTransaction();
		
		session.persist(l1);//laptop shud save first bcoz it is parent table(having primary key)
		session.persist(e);//child table

		ts.commit();
		System.out.println(e);

		session.close();
		sessionFactory.close();
	}

}
