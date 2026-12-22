import java.util.ArrayList;
import java.util.List;


public class student {
     private String name;
     List<cours>courses=new ArrayList<>();

     public student(String name){
       this.name=name;
     }

     public String getname(){
        return this.name;
     }

     public void enroll(cours c){
        if (!this.courses.contains(c)){
        this.courses.add(c);
        c.enroll(this);
        }
     }
}
