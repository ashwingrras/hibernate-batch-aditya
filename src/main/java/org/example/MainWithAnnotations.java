package org.example;

import org.example.modal_with_annotations.Person;
import org.example.modal_with_annotations.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;

public class MainWithAnnotations
{
    public static void main(String[] args)
    {
        StandardServiceRegistry ssr=new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();
        Metadata meta=new MetadataSources(ssr).getMetadataBuilder().build();

        SessionFactory factory=meta.getSessionFactoryBuilder().build();
        Session session=factory.openSession();

        Transaction t=session.beginTransaction();
        /*Person person = new Person();
        person.setName("suman");
        person.setId(100L);
        session.save(person);
        Student student = new Student();
        student.setName("Anuj");
        student.setId(2L);
        student.setMobileNo("0000000");
        session.update(student);
        t.commit();*/
        Person person = session.get(Person.class, 1);
        System.out.println("person "+person.getName());
        session.close();
        System.out.println("success");
    }
}
