package com.example.Crud;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App 
{
    public static void main( String[] args )
    {
    	Login L = new Login();
    	
    	L.setId(123);
    	L.setName("Vikas");
    	L.setAge(21);
    	L.setCity("Salem");
    	
    	
    	
    	
    	
    	
    	Configuration con = new Configuration();
    	con.configure();
    	
    	
    	SessionFactory Sf = con.buildSessionFactory();
    	
    	Session S =  Sf.openSession();
    	
    	Transaction T = S.beginTransaction();
    	
    	S.save(L);
    	T.commit();
    	
    	
    }
}
