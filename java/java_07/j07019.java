import java.util.*;
import java.io.*;

class data1{
    String ma,ten;
    long price1,price2;
    
    public data1(Scanner sc){
        ma = sc.nextLine();
        ten = sc.nextLine();
        price1 = sc.nextLong();
        price2 = sc.nextLong();
    }
    
}

class data2{
    String ma_hd;String id;
    long sluong;
    data1 a;
    
    public data2(Scanner sc,int i){
        id = ma_hd + String.format("-03%d",i);
        sluong = sc.nextLong();
    }
    public long tong(){
        if(ma_hd.substring(2,3).equals("1")) return a.price1 * sluong;
        else return a.price2 * sluong;
    }
    public long sale(){
        if(sluong >= 150) return tong() * 50/100;
        else if(sluong >= 100) return tong() * 50/100;
        else return tong() * 15/100;
    }
    public long price(){
        return tong() - sale();
    }
    @Override
    public String toString(){
        return String.format("%s %s %d %d",id,a.ten,sale(),price());
    }
}

public class j07019 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc1 = new Scanner(new FileInputStream("src/DATA1.in"));
        Scanner sc2 = new Scanner(new FileInputStream("src/DATA2.in"));
        
        int n = sc1.nextInt(); sc1.nextLine();
        HashMap<data1,String> map = new HashMap<>();
        for(int i=0;i<n;i++){
            data1  a = new data1(sc1);
            map.put(a,a.ma);
        }
        int m = sc2.nextInt(); sc2.nextLine();
        ArrayList<data2> list = new ArrayList<>();
        for(int i=0;i<n;i++){
            data2 b = new data2(sc2,i+1);
            String ma_id = b.id.substring(0,2);
            map.get(ma_id);
        }
        for(data2 x : list) System.out.println(x);
    }
}
