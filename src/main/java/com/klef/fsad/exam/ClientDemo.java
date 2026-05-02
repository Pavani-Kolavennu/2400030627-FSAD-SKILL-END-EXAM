package com.klef.fsad.exam;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
public class ClientDemo {

    static SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
   static  Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        Session session = factory.openSession();
       Transaction tx = session.beginTransaction();
        int choice;
        do
        {
           choice = sc.nextInt();
            switch(choice)
            {
                case 1: insertHospital(); break;
                case 2: ViewHospital(); break;
                default: System.out.println("Exit");
            }

        } while(choice != 3);
        tx.commit();
        session.close();
        sc.close();
    }

    public static void insertHospital()
    {
        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();
        System.out.println("Enter name:");
        String name = sc.next();
        System.out.println("Enter description:");
        String desc = sc.next();
        System.out.println("Enter date:");
        String date = sc.next();
        System.out.println("Enter status:");
        String status = sc.next();
        Hospital h = new Hospital();
        h.setName(name);
        h.setDesc(desc);
        h.setDate(date);
        h.setStatus(status);
        session.persist(h);
        tx.commit();
        session.close();
    }

    public static void ViewHospital()
    {
        Session session = factory.openSession();

        System.out.println("Enter ID:");
        int id = sc.nextInt();
        Hospital h = session.get(Hospital.class, id);
        if(h != null)
        {
            System.out.println("Hospital Name: " + h.getName());
            System.out.println("Hospital Description: " + h.getDesc());
            System.out.println("Date: " + h.getDate());
            System.out.println("Status: " + h.getStatus());
        }
        else
        {
            System.out.println("Record not found");
        }
        session.close();
    }
}