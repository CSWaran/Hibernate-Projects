package com.example.HibernateTest;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.example.Entity.Input;

public class App {
	public static void main(String[] args) {
		
		
		Input I = new Input();
		
		I.setName("Sachin");
		I.setAge(21);
		I.setCity("Bengaluru");
		I.setId(7405);
		
		

		Configuration Con = new Configuration();
		Con.configure();

		SessionFactory Sf = Con.buildSessionFactory();

		Session S = Sf.openSession();

		Transaction T = S.beginTransaction();

		S.save(I);
		T.commit();

	}
}
