import java.util.*;

class sv01 {
    
    String ma,ten,lop,dob;
    float gpa;
    
    public sv01(Scanner sc,int i){
        ma = String.format("B20DCCN%03d",i);
        ten = sc.nextLine();
        lop = sc.nextLine();
        dob = sc.nextLine();
        gpa = Float.parseFloat(sc.nextLine());
    }
    
    public String new_dob(){
        String[] word = dob.trim().split("/");
        int d = Integer.parseInt(word[0]);
        int m = Integer.parseInt(word[1]);
        int y = Integer.parseInt(word[2]);
        return String.format("%02d/%02d/%04d",d,m,y);
    }
    
    @Override 
    public String toString(){
        return String.format("%s %s %s %s %.2f",ma,ten,lop,new_dob(),gpa);
    }
}

public class j05003 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); sc.nextLine();
        
        ArrayList<sv01> list = new ArrayList<>();
        for(int i=0;i<n;i++){
            list.add(new sv01(sc,i+1));
        }
        for(sv01 x : list) System.out.println(x);
        
    }
}
