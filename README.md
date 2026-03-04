# Spring Dependency Injection – Student Management

This project demonstrates **Dependency Injection in Spring** using **Constructor Injection** and **Setter Injection**.

## Project Description

In this project a Student class is created and the student details are injected using Spring IoC container.

The details include:
* Student ID
* Student Name
* Course
* Academic Year

#--> Both **XML Configuration** and **Annotation Configuration** are implemented.

## Technologies Used:
* Java
* Spring Framework
* Spring Boot
* Maven

## Project Structure:
* **Student.java** – POJO class containing student details
* **beans.xml** – XML configuration for dependency injection
* **XmlMain.java** – Main class to run XML configuration
* **StudentConfig.java** – Annotation based configuration class
* **AnnotationMain.java** – Main class to run annotation configuration

## Dependency Injection Types Used
1. Constructor Injection
2. Setter Injection

## Output
The Spring IoC container creates the Student object and injects the required values automatically.
