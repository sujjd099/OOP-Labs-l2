import dz.univ.mangment.student;

public class start {
    public static void main(String[] args) throws Exception {

        //give values
        System.out.println("hello java");
        student s1 =new student (931,"soujoud");
        student s2= new student (001,"ahmed",12.00,"master1");

        //use methods
        s1.display();
        s2.display();

        if(s1.admitted()){
            System.out.println("the student "+s1.getFullname()+" is admitted");

        }else{
            System.out.println("the student "+s1.getFullname()+" is not admitted");
        }
        if(s2.admitted()){
            System.out.println("the student "+s2.getFullname()+" is admitted");

        }else
            System.out.println("the student "+s2.getFullname()+" is not admitted");

        s2.change("master 2");
        

//Homework part
//line A
 //s1.fullname="amine b.";
 //there is error!
 //line B
 //s1.grade=19.5;
 //error
 //1.the exact error in line B: we can't change grade because it's private we must use getgrade
//2.displayprofile is a method on student class so it can access the private attributes
    


    }
}

