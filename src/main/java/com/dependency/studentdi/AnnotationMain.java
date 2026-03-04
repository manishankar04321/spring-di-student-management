package com.dependency.studentdi;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.example.studentdi.config.StudentConfig;
import com.example.studentdi.model.Student;

public class AnnotationMain {

    private static ApplicationContext context;

	public static void main(String[] args) {

        context = new AnnotationConfigApplicationContext(StudentConfig.class);

        Student s = context.getBean(Student.class);

        s.displayStudent();
    }
}