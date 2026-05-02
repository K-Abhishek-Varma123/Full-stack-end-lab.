package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {
        // 1. Configure Hibernate and build SessionFactory
        Configuration configuration = new Configuration();
        configuration.configure("hibernate.cfg.xml");
        SessionFactory sessionFactory = configuration.buildSessionFactory();

        // I. Insert a new record into the database
        Long generatedId = insertRecord(sessionFactory);

        // II. View the record based on the ID
        if (generatedId != null) {
            viewRecord(sessionFactory, generatedId);
        }

        // Close the SessionFactory
        sessionFactory.close();
    }

    private static Long insertRecord(SessionFactory sessionFactory) {
        Session session = sessionFactory.openSession();
        Transaction transaction = null;
        Long generatedId = null;

        try {
            transaction = session.beginTransaction();

            // Create a new Hospital object
            Hospital hospital = new Hospital(
                    "Apollo Hospital",
                    "A leading multi-specialty healthcare provider.",
                    new Date(),
                    "Active",
                    "Chennai"
            );

            // Save the object (persist is the modern JPA/Hibernate approach)
            session.persist(hospital);

            transaction.commit();
            System.out.println("Record inserted successfully!");
            generatedId = hospital.getId(); // Retrieve the auto-generated ID

        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            session.close();
        }

        return generatedId;
    }

    private static void viewRecord(SessionFactory sessionFactory, Long id) {
        Session session = sessionFactory.openSession();

        try {
            // Retrieve the object by ID
            Hospital hospital = session.get(Hospital.class, id);

            if (hospital != null) {
                System.out.println("\n--- Hospital Details Retrieved ---");
                System.out.println("ID: " + hospital.getId());
                System.out.println("Name: " + hospital.getName());
                System.out.println("Description: " + hospital.getDescription());
                System.out.println("Date: " + hospital.getDate());
                System.out.println("Status: " + hospital.getStatus());
                System.out.println("Location: " + hospital.getLocation());
                System.out.println("----------------------------------\n");
            } else {
                System.out.println("No hospital found with ID: " + id);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
}
