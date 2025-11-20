package com.dk.secondLevelCache;

import java.util.Arrays;

import org.hibernate.Session;
import org.hibernate.SessionFactory;

import org.hibernate.cfg.Configuration;

public class MainSC {
	public static void main(String[] args) {

		SessionFactory sf = new Configuration()
				.addAnnotatedClass(com.dk.secondLevelCache.LaptopSC.class).configure()
				.buildSessionFactory();

		Session session = sf.openSession();

		LaptopSC l1 = session.get(LaptopSC.class, 2);
		System.out.println(l1);	
		session.close();
		
		Session session1 = sf.openSession();

		LaptopSC l2 = session1.get(LaptopSC.class, 2);
		System.out.println(l2);
		session1.close();
		
		
		sf.close();
	}

}
