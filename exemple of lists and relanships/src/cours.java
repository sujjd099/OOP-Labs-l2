import java.util.ArrayList;
import java.util.List;

public class cours {

    private String name;
    List<student>students=new ArrayList<>();

    public cours(String name){
       this.name=name;
     }

     public String getname(){
        return this.name;
     }

     public void enroll(student s){
        if(!this.students.contains(s)){
        this.students.add(s);
        s.enroll(this);
        }
        
     }



}
