package com.example.CRUD;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.example.entities.EMP;


public class App 
{
    public static void main( String[] args )
    {
    	EMP T = new EMP();
    	
    	T.setName("Cswaran");
    	T.setAge(21);
    	T.setCity("Trichy");
    	T.setId(75);
    
    	
    	
    	
    	Configuration con = new Configuration();
    	con.configure();
    	
    	
    	SessionFactory sf = con.buildSessionFactory();
    	
    	Session s = sf.openSession();
    	
    	Transaction t = s.beginTransaction();
    	
    	s.save(T);
    	t.commit();
    	
    	
    	
        
    }
}
