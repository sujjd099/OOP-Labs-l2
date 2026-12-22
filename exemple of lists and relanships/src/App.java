public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");

        student s1=new student("soujoud");
         student s2=new student("ishake");
          student s3=new student("bella");

        cours c1= new cours("java");
        cours c2= new cours("c");
        cours c3= new cours("analyse");

        s1.enroll(c1);
        s1.enroll(c2);
        s2.enroll(c3);
        s3.enroll(c2);
        s3.enroll(c1);
        s3.enroll(c3);
       
        System.out.println("the corses of "+s1.getname()+" is:");
        for(int i=0 ;i<s1.courses.size();i++){
        
         System.out.println(s1.courses.get(i).getname());
        
    }
    System.out.println("the corses of "+s2.getname()+" is:");
      for(int i=0 ;i<s2.courses.size();i++){
          
            System.out.println(s2.courses.get(i).getname());
    }  
    System.out.println("the corses of "+s3.getname()+" is:");
    for(int i=0 ;i<s3.courses.size();i++){
           
            System.out.println(s3.courses.get(i).getname());
    }

}
}
