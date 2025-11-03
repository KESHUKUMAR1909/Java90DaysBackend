package org.example;

import org.example.Greeting.GreetingService;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main(String args[]){
        ApplicationContext ap = new AnnotationConfigApplicationContext("org.example");
        GreetingService en = (GreetingService) ap.getBean("EnglishGreetService");
        en.greet();
    }
}
