package com.klu.main;

import com.klu.entity.service;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class mainclass 
{
    public static void main(String[] args)
    {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(service.class);
        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();
        Transaction tx;
        tx = session.beginTransaction();
        service serv = new service("keerthana", new Date(), "Active");
        session.persist(serv);
        tx.commit();
        System.out.println("Service Record Inserted Successfully");
        tx = session.beginTransaction();
        service service = session.get(service.class, 1);
        if(service != null)
        {
            service.setName("keerthana");
            service.setStatus("Updated");
            session.merge(service);
            System.out.println("Record Updated Successfully");
        }
        else
        {
            System.out.println("Record Not Found");
        }

        tx.commit();
        service updatedService = session.get(service.class, 1);
        if(updatedService != null)
        {
            System.out.println(updatedService);
        }
        session.close();
        sf.close();
    }
}