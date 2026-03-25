package org.example;

import org.example.modal_with_annotations.Person;
import org.example.modal_without_annotations.Course;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class MainWithoutAnnotations
{
    public static void main(String[] args)
    {
        System.out.println("Hello and welcome!");
        try
        {
            SessionFactory sessionFactory = new Configuration().configure().buildSessionFactory();
            // Open a session
            Session session = sessionFactory.openSession();
            session.beginTransaction();
            /*Course person = new Course();
            person.setName("mern");
            person.setDuration("6 month");
            session.save(person);*/
            Course course = session.get(Course.class, 1L);
            System.out.println("course "+course.getName());
            Course course2 = session.get(Course.class, 1L);
            System.out.println("course "+course2.getName());
            //session.getTransaction().commit();
            Course course3 = session.get(Course.class, 1L);
            System.out.println("course "+course3.getName());
            session.getTransaction().commit();
            session.close();
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }
}
