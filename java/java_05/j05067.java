import java.util.*;

class m {
    String ma;
    long sluong;
    public m(Scanner sc){
        ma = sc.next();
        sluong = sc.nextLong();
    }
    public String hang(){
        String res = ma.substring(3,5);
        String a = ma.substring(3,5);
        
        if(a.equals("TN")) return "Trong Nuoc";
        else {
            if(res.equals("BP")) return "British Petro";
            else if(res.equals("ES")) return "Esso";
            else if(res.equals("SH")) return "Shell";
            else if(res.equals("CA")) return "Castrol";
            else return "Mobil";
        }
    }
    public long don_gia(){
        String s = ma.substring(0,1);
        if(s.equals("X")) return 128000;
        else if(s.equals("D")) return 11200;
        else return 9700;
    }
    public long tong(){
        return sluong * don_gia();
    }
    public long thue(){
        String s = ma.substring(0,1);
        String a = ma.substring(3,5);
        
        if(a.equals("TN")) return 0;
        else{
            if(s.equals("X")) return tong()*3/100;
            else if(s.equals("D")) return tong()*35/1000;
            else return tong()*2/100;
        }
    }
    public long price(){
        return tong() + thue();
    }
    @Override
    public String toString(){
        return String.format("%s %s %d %d %d",ma,hang(),don_gia(),thue(),price());
    }
}

public class j05067 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); sc.nextLine();
        ArrayList<m> list = new ArrayList<>();
        
        for(int i=0;i<n;i++){
            list.add(new m(sc));
        }
        for(m x : list) System.out.println(x);
    }
}
