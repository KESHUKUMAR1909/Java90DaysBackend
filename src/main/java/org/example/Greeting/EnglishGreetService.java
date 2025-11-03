package org.example.Greeting;

@Component
public class EnglishGreetService implements  GreetingService{
    @Override
    public void GreetStudent(String name){
        System.out.println("Hello " +name);
    }
}
