import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) throws Exception {
        int [] scores=new int [3];
        scores[0]=14;
        scores[1]=16;
        scores[2]=12;
        int total=0;
        for (int i=0;i<scores.length;i++){
            total+=scores[i];
        }
        System.out.println("the total is: "+total);

        List<String>guest=new ArrayList<>();
         guest.add("meriem");
         guest.add("soujoud");
         System.out.println("the size of the list: "+ guest.size() );
        System.out.println("the size of the array : "+ scores.length);
        for(int j=0;j<guest.size();j++){
            System.out.println("welcom "+guest.get(j));
        }




    }
}
