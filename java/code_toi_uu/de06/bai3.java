
package de06;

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
class mh{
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
    String ma_kh,ma_mh;
    long sl;
    kh a;
    mh b;
    String ma;
    public hd(String ma_kh,String ma_mh,long sl,kh a,mh b){
        this.ma = ma;
        this.ma_kh = ma_kh;
        this.ma_mh = ma_mh;
        this.sl = sl;
        this.a = a;
        this.b = b;
      
    }
    public long tt(){
        return sl*b.ban;
    }
    public long ln(){
        return sl*b.ban - sl*b.mua;
    }
    @Override 
    public int compareTo(hd o){
        return Long.compare(o.ln(),this.ln());
    }
    @Override 
    public String toString(){
        return String.format("%s %s %s %s %d %d %d",ma,a.ten,a.dc,b.ten,sl,tt(),ln());
    }
}

public class bai3 {
    public static void main(String[] args) {
        Scanner sc = new Sc
        int n =sc.nextInt();sc.nextLine();
        HashMap<String,kh> kh_id = new HashMap<>();
        for(int i=0;i<n;i++){
            kh a = new kh(sc);
            String ma_kh = String.format("KH%03d",i+1);
            kh_id.put(ma_kh,a);
        }
        int m =sc.nextInt();sc.nextLine();
        HashMap<String,mh> mh_id = new HashMap<>();
        for(int i=0;i<m;i++){
            mh b = new mh(sc);
            String ma_mh = String.format("MH%03d",i+1);
            mh_id.put(ma_mh,b);
        }
        int k =sc.nextInt();sc.nextLine();
        ArrayList<hd> list = new ArrayList<>();
        for(int i=0;i<k;i++){
            String ma_kh = sc.next();
            String ma_mh = sc.next();
            long sl = Long.parseLong(sc.next());
            String ma = String.format("HD%03d",i+1);
            kh a = kh_id.get(ma_kh);
            mh b = mh_id.get(ma_mh);
            hd x =new hd(ma_kh,ma_mh,sl,a,b);
            x.ma = ma;
            list.add(x);
        }
        Collections.sort(list);
        for(hd x : list) System.out.println(x);
    }
}
