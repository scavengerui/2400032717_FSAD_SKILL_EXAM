package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import java.util.*;

public class ClientDemo
{
    public static void main(String[] args)
    {
        SessionFactory sf = new Configuration()
                .configure()
                .addAnnotatedClass(Booking.class)
                .buildSessionFactory();

        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        Booking b1 = new Booking("Siva","2026-03-10","Confirmed");
        Booking b2 = new Booking("Rahul","2026-03-11","Pending");

        session.save(b1);
        session.save(b2);

        tx.commit();

        session.beginTransaction();

        Query q = session.createQuery("from Booking");
        List<Booking> list = q.list();

        for(Booking b:list)
        {
            System.out.println(b.getId()+" "+b.getName()+" "+b.getDate()+" "+b.getStatus());
        }

        session.getTransaction().commit();

        session.close();
        sf.close();
    }
}