/*
Cre: Chicothecat 
 */

package mang_doi_tuong;

import java.util.*;
import java.io.*;

// 2 diem ut 
// diem chuan la 20.5
// dsach giam dan, msv tang dan 
class sv implements Comparable<sv>{
    String ma,ten,dt;
    double diem;
    int kv;
    public sv(Scanner sc,int i){
        ma = String.format("TS%02d",i);
        ten = sc.nextLine();
        diem = Double.parseDouble(sc.nextLine());
        dt = sc.nextLine();
        kv = Integer.parseInt(sc.nextLine());
    }
    public double diem_kv(){
        if(kv==1) return 1.5;
        else if(kv==2) return 1;
        else return 0;
    }
    public double diem_dt(){
        if(dt.equals("Kinh")) return 0;
        else return 1.5;
    }
    public double tong(){
        return diem + diem_dt()+diem_kv();
    }
    public String tt(){
        if(tong() >=20.5) return "Do";
        else return "Truot";
    }
    public String name(){
        String[] word = ten.trim().toLowerCase().split("\\s+");
        String res="";
        for(int i=0;i<word.length;i++){
            res+= word[i].substring(0,1).toUpperCase() + word[i].substring(1);
            if(i<word.length-1) res+=" ";
        }
        return res;
    }
    @Override 
    public int compareTo(sv o){
        int cmp = Double.compare(o.tong(),this.tong());
        if(cmp!=0) return cmp;
        return this.ma.compareTo(o.ma);
    }
    @Override
    public String toString(){
         return String.format("%s %s %.1f %s",ma,name(),tong(),tt());
        //return String.format("%s",ma);
    }
}

public class j7057 {
    public static void main(String[] args) throws Exception{
        //Scanner sc = new Scanner(new File("src/mang_doi_tuong/DATA.in"));
         Scanner sc = new Scanner(new File("THISINH.in"));
        int n = sc.nextInt(); sc.nextLine();
        ArrayList<sv> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            list.add(new sv(sc,i+1));
        }
        Collections.sort(list);
        for(sv x : list) System.out.println(x);
    }
}
