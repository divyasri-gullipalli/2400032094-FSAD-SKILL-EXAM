package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;

public class ClientDemo 
{

public static void main(String[] args)
{

SessionFactory factory = new Configuration()
.configure()
.addAnnotatedClass(Payment.class)
.buildSessionFactory();

Session session = factory.openSession();

Transaction tx = session.beginTransaction();


// Insert record using persistent object
Payment p = new Payment("Divya", new Date(), "SUCCESS", 5000);

session.save(p);

System.out.println("Payment Inserted");

tx.commit();

session.beginTransaction();


// Delete using HQL named parameter
Query q = session.createQuery("delete from Payment where id = :pid");

q.setParameter("pid",1);

int result = q.executeUpdate();

System.out.println("Deleted Records : "+result);

session.getTransaction().commit();

session.close();
factory.close();

}

}