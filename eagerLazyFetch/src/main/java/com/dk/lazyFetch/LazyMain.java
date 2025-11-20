package com.dk.lazyFetch;

import java.util.Arrays;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class LazyMain {
	public static void main(String[] args) {

		LaptopLazy l1 = new LaptopLazy();
		l1.setLid(1);
		l1.setBrand("Dell");
		l1.setRam(16);

		LaptopLazy l2 = new LaptopLazy();
		l2.setLid(2);
		l2.setBrand("Apple");
		l2.setRam(32);

		LaptopLazy l3 = new LaptopLazy();
		l3.setLid(3);
		l3.setBrand("Lenovo");
		l3.setRam(8);

		EmpLazy e1 = new EmpLazy();
		e1.setId(101);
		e1.setName("Arpit");
		e1.setLaptopLazy(Arrays.asList(l2, l3));

		EmpLazy e2 = new EmpLazy();
		e2.setId(102);
		e2.setName("Bharti");
		e2.setLaptopLazy(Arrays.asList(l1));

		SessionFactory sf = new Configuration().addAnnotatedClass(com.dk.lazyFetch.EmpLazy.class)
				.addAnnotatedClass(com.dk.lazyFetch.LaptopLazy.class).configure().buildSessionFactory();

		Session session = sf.openSession();
		Transaction tc = session.beginTransaction();

		session.persist(e1);
		session.persist(e2);
		session.persist(l1);
		session.persist(l2);
		session.persist(l3);
		
		EmpLazy e5 = session.get(EmpLazy.class, 102);
		   System.out.println(e5);

		tc.commit();

		session.close();

//		Session session1 = sf.openSession();
//
//		EmpLazy e5 = session1.get(EmpLazy.class, 101);
//	   // System.out.println(e5);
//
//		session1.close();
		sf.close();
	}

}
