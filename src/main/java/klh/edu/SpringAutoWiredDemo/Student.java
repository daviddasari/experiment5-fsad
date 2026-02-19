package klh.edu.SpringAutoWiredDemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Student {

    private int id = 1;
    private String name = "David";
    private String gender = "Male";

    @Autowired
    private Certification certification;

    public void show() {
        System.out.println(id+" "+name+" "+gender);
        certification.display();
    }
}