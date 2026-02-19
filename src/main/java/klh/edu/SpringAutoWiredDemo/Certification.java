package klh.edu.SpringAutoWiredDemo;

import org.springframework.stereotype.Component;

@Component
public class Certification {

    private int id;
    private String name;
    private String dateOfCompletion;

    public Certification() {
        id = 101;
        name = "Java Certification";
        dateOfCompletion = "2026";
    }

    public void display() {
        System.out.println(id+" "+name+" "+dateOfCompletion);
    }
}