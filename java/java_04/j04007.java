import java.util.*;


class nv {
    String ma,ten,gender,dob,dc,mst,date;
    public nv(Scanner sc){
        ma = String.format("00001");
        ten = sc.nextLine();
        gender = sc.nextLine();
        dob = sc.nextLine();
        dc = sc.nextLine();
        mst = sc.nextLine();
        date = sc.nextLine();
    }
    @Override 
    public String toString(){
        return ma+" "+ten+" "+gender+" "+dob+" "+dc+" "+mst+" "+date;
    }
}

public class j04007 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        nv a = new nv(sc);
        System.out.println(a);
    }
}
