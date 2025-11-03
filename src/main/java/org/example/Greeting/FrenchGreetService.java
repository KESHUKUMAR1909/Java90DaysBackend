package org.example.Greeting;

@Component
public class FrenchGreetService implements GreetingService {
    @Override
    public void GreetStudent(String name){
        System.out.println("Bonjour " +name);
    }
}
