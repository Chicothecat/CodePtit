package hashmap;

import java.util.*;
import java.io.*;

class hs{
    String ma,ten,lop;
    public hs(Scanner sc){
        ma = sc.nextLine();
        ten = sc.nextLine();
        lop = sc.nextLine();
    }
}
class mh{
    String ma,ten;
    long tc;
    public mh(Scanner sc){
        ma = sc.nextLine();
        ten = sc.nextLine();
        tc = Long.parseLong(sc.nextLine());
    }
}
class bd implements Comparable<bd>{
    String ma_sv, ma_mon; 
    long diem;
    hs a; mh b;
    public bd(String ma_sv,String ma_mon,long diem,hs a,mh b){
        this.ma_sv = ma_sv;
        this.ma_mon = ma_mon;
        this.diem = diem;
        this.a = a;
        this.b = b;
    }
    @Override 
    public int compareTo(bd o){
        int cmp = Long.compare(o.diem,this.diem);
        if(cmp!=0) return cmp;
        return this.ma_sv.compareTo(o.ma_sv);
    }
    @Override 
    public String toString(){
        return String.format("%s %s %s %d",ma_sv,a.ten,a.lop,diem);
    }
}

public class bai2 {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt(); sc.nextLine();
        HashMap<String,hs> mhs = new HashMap<>();
        for (int i = 0; i < n; i++) {
            hs a = new hs(sc);
            mhs.put(a.ma,a);
        }
        
        int m = sc.nextInt(); sc.nextLine();
        HashMap<String,mh> mmh = new HashMap<>();
        for (int i = 0; i < m; i++) {
            mh b = new mh(sc);
            mmh.put(b.ma,b);
        }
        
        int k = sc.nextInt(); sc.nextLine();
        ArrayList<bd> list = new ArrayList<>();
        for (int i = 0; i < k; i++) {
            String ma_sv = sc.next();
            String ma_mon = sc.next();;
            long diem = Long.parseLong(sc.next());
            hs a = mhs.get(ma_sv);
            mh b = mmh.get(ma_mon);
            
            bd c = new bd(ma_sv, ma_mon, diem, a, b);
            list.add(c);
        }
        Collections.sort(list);
        
        String id_mon = sc.next();
        mh b = mmh.get(id_mon);
        
        System.out.println("MON "+b.ma+" "+b.ten);
        
        for(bd x : list){
            if(x.ma_mon.equals(id_mon)){
                System.out.println(x);
            }
        }
    }
}
