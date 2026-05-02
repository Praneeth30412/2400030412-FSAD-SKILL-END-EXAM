package com.klef.fsad.exam.hql;

import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.MutationQuery;



public class ClientDemo {

	public static void main(String args[]) 
	{
		ClientDemo d = new ClientDemo();
		//d.addDelivery();
	   d.deleteDelivery();
		
	}

	public void addDelivery() 
	{
		Configuration cfg = new Configuration();
		cfg.configure("hibernate.cfg.xml");

		SessionFactory sf = cfg.buildSessionFactory();
		Session session = sf.openSession();

		Delivey delivey = new Delivey();

		delivey.setId(1);
		delivey.setName("Drinks");
		delivey.setDate("12-01-2026");
		delivey.setStatus("Delivered");
		

		Transaction t = session.beginTransaction();

		session.persist(delivey);

		t.commit();

		System.out.println("Delivery added Successfully");

		session.close();
		sf.close();
	}

	public void deleteDelivery() 
	{
		Configuration cfg = new Configuration();
	    cfg.configure("hibernate.cfg.xml");

	    SessionFactory sf = cfg.buildSessionFactory();
	    
	    Session session = sf.openSession();
	    
	    Transaction t = session.beginTransaction();

	    Scanner sc = new Scanner(System.in);
	    

	    System.out.println("Enter Delivery ID: ");
	    int id = sc.nextInt(); 
	    
	    String hql = "delete from Delivey where id = ?1";

	    MutationQuery qry = session.createMutationQuery(hql);
	    qry.setParameter(1, id);
	    
	    int n = qry.executeUpdate();
	    
	    t.commit();
	    if(n>0) {
	    	System.out.println(n + "Delivery is deleted successfully");
	    }else {
	    	System.out.println("Delivery ID Not found");
	    }
	    
	    sc.close();
	    session.close();
	    sf.close();
}
}
