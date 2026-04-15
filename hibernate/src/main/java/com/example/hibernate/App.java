package com.example.hibernate;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.example.Entities.Signup;

public class App {
	public static void main(String[] args) {

		Signup user = new Signup();

		user.setId(75);
		user.setAge(21);
		user.setName("CSWaran");
		user.setCity("Bengaluru");

		Configuration con = new Configuration();

		con.configure();

		SessionFactory sf = con.buildSessionFactory();

		Session S = sf.openSession();

		Transaction T = S.beginTransaction();

		S.save(user);
		T.commit();

	}
}
