package dz.univ.mangment;

public class student {
    private int studentID;
    private String fullname;
    private String major;
    private double grade;
 public student(int studentID,String fullname){
    this.studentID=studentID;
    this.fullname=fullname;
    this.grade=0.0;
    this.major="2nd LMD";
 }

public student (int studentID  , String fullname , double grade, String major){
    this.studentID=studentID;
    this.fullname=fullname;
    this.grade=grade;
    this.major=major;
 }
 public int getStudentID() {
    return studentID;
}

public String getFullname() {
    return fullname;
}

public String getmajor() {
    return major;
}

public double getGrade() {
    return grade;
}
public void display(){
    System.out.println("full name : "+this.fullname);
    System.out.println("ID : "+ this.studentID);
    System.out.println("major: "+this.major);
    System.out.println("grade :" +this.grade);
}
public boolean admitted(){
    if (this.grade>=10.0){
        return true;
    }else {
        return false ;
    }
}
public void change(String major){
    this.major=major;
    System.out.println("the new major is: "+this.major);
}
}


    

