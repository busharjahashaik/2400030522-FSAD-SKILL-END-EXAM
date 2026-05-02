package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.Date;
import java.util.Scanner;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        SessionFactory factory = new Configuration().configure().buildSessionFactory();
        Session session = factory.openSession();
        Scanner sc = new Scanner(System.in);

        // INSERT
        session.beginTransaction();

        Hospital h = new Hospital(
                "Apollo Hospital",
                "Multi-speciality hospital",
                new Date(),
                "Active",
                "Hyderabad",
                500
        );

        session.save(h);
        session.getTransaction().commit();

        System.out.println("Record Inserted Successfully!");

        // FETCH
        System.out.print("Enter Hospital ID: ");
        int id = sc.nextInt();

        Hospital fetched = session.get(Hospital.class, id);

        if (fetched != null) {
            System.out.println("Name: " + fetched.getName());
            System.out.println("Status: " + fetched.getStatus());
        } else {
            System.out.println("Not Found");
        }

        session.close();
        factory.close();
    }
}