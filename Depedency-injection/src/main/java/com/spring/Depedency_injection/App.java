package com.spring.Depedency_injection;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.spring.Depedency_injection.dto.Doctors;
import com.spring.Depedency_injection.dto.Hospital;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        ApplicationContext context=new ClassPathXmlApplicationContext("META-INF/beans.xml");
        System.out.println(context.getBean(Hospital.class));
        System.out.println(context.getBean("doc1",Doctors.class));
        System.out.println(context.getBean("doc2",Doctors.class));
    }
}
