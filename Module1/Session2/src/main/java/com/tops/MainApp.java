package com.tops;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainApp {

    public static void main(String[] args) {

        ApplicationContext context =
                new ClassPathXmlApplicationContext(
                        "applicationContext.xml");

        StudentSession session =
                context.getBean("studentSession",
                        StudentSession.class);

        // Step 1: Store student details
        System.out.println("Student Login");

        session.setAttribute("studentName", "Rahul");
        session.setAttribute("course", "Core Java");

        System.out.println("Student details stored.");

        // Step 2: Access stored details
        System.out.println("\nStudent Dashboard");

        System.out.println("Name: "
                + session.getAttribute("studentName"));

        System.out.println("Course: "
                + session.getAttribute("course"));

        // Step 3: Destroy session data
        session.destroySession();

        System.out.println("\nSession destroyed.");

        System.out.println("Student Name: "
                + session.getAttribute("studentName"));

        ((ClassPathXmlApplicationContext) context).close();
    }
}
