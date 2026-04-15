package com.hibernate.Project1;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import com.example.entities.User;


public class App 
{
    public static void main( String[] args )
    {
    	
    	User user =  new User();
    	
    	user.setName("Cswaran");
    	user.setAge(18);
    	user.setCity("trichy");
    	user.setId(20231);
    
    	
    	
       Configuration cfg = new Configuration();
       cfg.configure();
       
       SessionFactory sf = cfg.buildSessionFactory();
       Session s = sf.openSession();
        Transaction t = s.beginTransaction();
        
        s.save(user);
        t.commit();
        
        
       
    }
}
