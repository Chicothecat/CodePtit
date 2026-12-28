
package hashmap;

import java.util.*;
import java.io.*;

class kh{
    String ten,gt,dob,dc;
    public kh(Scanner sc){
        ten = sc.nextLine();
        gt = sc.nextLine();
        dob = sc.nextLine();
        dc = sc.nextLine();
    }
}
class m {
    String ten,dvi;
    long mua,ban;
    public mh(Scanner sc){
        ten = sc.nextLine();
        dvi = sc.nextLine();
        mua = Long.parseLong(sc.nextLine());
        ban = Long.parseLong(sc.nextLine());
    }
}
class hd implements Comparable<hd>{
    String ma_kh,ma_mh; long sl;
    kh a; mh b;
    String ma;
    public hd(String ma_khString,String ma_mh,long sl,kh a,mh b){
        this.ma_kh = ma_kh;
        this.ma_mh = ma_mh;
        this.sl = sl;
        this.a = a;
        this.b = b;
    }
    public long tt(){
        return b.ban*sl;
    }
    public long profit(){
        return tt() - b.mua*sl;
    }
    @Override 
    public int compareTo(hd o){
        int cmp = Long.compare(o.profit(),this.profit());
        if(cmp!=0) return cmp;
        return this.ma.compareTo(o.ma);
    }
    @Override 
    public String toString(){
        return String.format("%s %s %s %s %d %d %d",ma,a.ten,a.dc,b.ten,sl,tt(),profit());
    }
}

public class bai1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); sc.nextLine();
        HashMap<String,kh> kh_id = new HashMap<>();
        for (int i = 0; i < n; i++) {
            String s = String.format("KH%03d",i+1);
            kh a = new kh(sc);
            kh_id.put(s,a);
        }
        int m = sc.nextInt(); sc.nextLine();
        HashMap<String,mh> mh_id = new HashMap<>();
        for (int i = 0; i < m; i++) {
            String s = String.format("MH%03d",i+1);
            mh b = new mh(sc);
            mh_id.put(s,b);
        }
        int k = sc.nextInt(); sc.nextLine();
        ArrayList<hd> list = new ArrayList<>();
        for (int i = 0; i < k; i++) {
            String ma_kh = sc.next();
            String ma_mh = sc.next();
            long sl = Long.parseLong(sc.next());
            kh a = kh_id.get(ma_kh);
            mh b = mh_id.get(ma_mh);
            String ma = String.format("HD%03d",i+1);
            hd c = new hd(ma_kh,ma_mh,sl,a,b);
            c.ma = ma;
            list.add(c);
        }
        Collections.sort(list);
        for(hd x : list) System.out.println(x);
    }
}
