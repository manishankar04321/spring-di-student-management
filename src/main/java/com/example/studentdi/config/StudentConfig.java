package com.example.studentdi.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import com.example.studentdi.model.Student;

@Configuration
public class StudentConfig {

    @Bean
    Student student() {

        Student s = new Student(102, "Mani", "AI & ML", 4);

        // Setter Injection
        s.setCourse("Data Science");
        s.setYear(3);

        return s;
    }
}