package com.dependency.studentdi;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;
import com.example.studentdi.model.Student;

public class XmlMain {

    private static ApplicationContext context;

	public static void main(String[] args) {

        context = new ClassPathXmlApplicationContext("beans.xml");

        Student s = (Student) context.getBean("student");

        s.displayStudent();
    }
}