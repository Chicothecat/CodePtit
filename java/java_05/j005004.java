import java.util.*;

class sv {
    String ten,lop,dob,ma;
    double gpa;
    public sv(Scanner sc,int i){
        ma = String.format("B20DCCN%03d",i);
        ten = sc.nextLine();
        lop = sc.nextLine();
        dob = sc.nextLine();
        gpa = Double.parseDouble(sc.nextLine());
    }
    public String new_ten(){
        String res ="";
        String[] word = ten.trim().toLowerCase().split("\\s+");
        for(int i=0;i<word.length;i++){
            res += word[i].toUpperCase().substring(0,1) + word[i].substring(1);
            if(i<word.length-1) res+= " ";
        }
        return res;
    }
    public String new_dob(){
        String[] word = dob.trim().split("/");
        int ngay = Integer.parseInt(word[0]);
        int thang = Integer.parseInt(word[1]);
        int nam = Integer.parseInt(word[2]);
        return String.format("%02d/%02d/%04d",ngay,thang,nam);
    }
    @Override
    public String toString(){
        return ma+" "+new_ten()+" "+lop+" "+new_dob()+" "+String.format("%.2f",(double) gpa);
    }
}

public class j005004 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); sc.nextLine();
        ArrayList<sv> list = new ArrayList<>();
        for(int i=0;i<n;i++){
            list.add(new sv(sc,i+1));
        }
        for(sv x : list) System.out.println(x);
    }
}
