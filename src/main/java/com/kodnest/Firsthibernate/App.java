package com.kodnest.Firsthibernate;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       System.out.println("Enter student name.marks,email");
       Student s1= new Student(sc.next(),sc.nextInt(),sc.next());
       
       //Hibernate step 7
       
       //Step-1: Load the configuration 
       Configuration c= new Configuration();
       c.configure("hibernate.cfg.xml");
       
       //step-2 create Session Factory
       SessionFactory f=c.buildSessionFactory();
       
       //step-3: open session
      Session s=f.openSession();
      
      //step-4 Begin transaction
      Transaction t=s.beginTransaction();
      
      //step-5 perform operations
      
      s.persist(s1);
      
      //step-6 commit transaction
      
      t.commit();
      
      //step-7 close Session and sessionfactory
      s.close();
      f.close();
      
       
    }
}
