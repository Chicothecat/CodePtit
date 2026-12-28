/*
Cre: Chicothecat 
 */
package mang_doi_tuong;

import java.util.*;
import java.io.*;

// diem tb giam dan 
// trung binh tinh den 2 so tp 
// bang nhau thi rank = nhau 
// gpa1: 3tc = gpa2: 3tc = gpa3:2tc 

class tbi implements Comparable<tbi>{
    String ten,ma;
    long rk;
    double gpa1,gpa2,gpa3;
    double tb;
    public tbi(Scanner sc,int i){
        ma = String.format("SV%02d",i);
        ten = sc.nextLine();
        gpa1 = Double.parseDouble(sc.nextLine());
        gpa2 = Double.parseDouble(sc.nextLine());
        gpa3 = Double.parseDouble(sc.nextLine());
        tb = (3*gpa1+3*gpa2+2*gpa3)/8;
    }
    public String name(){
        String[] word = ten.trim().toLowerCase().split("\\s+");
        String res="";
        for(int i=0;i<word.length;i++){
            res += word[i].substring(0,1).toUpperCase() + word[i].substring(1);
            if(i < word.length-1) res += " ";
        }
        return res;
    }
    @Override
    public int compareTo(tbi o){
        int cmp = Double.compare(o.tb,this.tb);
        if(cmp!=0) return cmp;
        return this.ma.compareTo(o.ma);
    }
    @Override
    public String toString(){
        return String.format("%s %s %.2f %d", ma,name(),tb,rk);
    }
}

public class j07054 {
    public static void main(String[] args) throws Exception{
        Scanner sc = new Scanner(new File("BANGDIEM.in"));
         //Scanner sc = new Scanner(new File("src/mang_doi_tuong/DATA.in"));
        int n = sc.nextInt(); sc.nextLine();
        ArrayList<tbi> list = new ArrayList<>();
        for(int i=0;i<n;i++) list.add(new tbi(sc,i+1));
        Collections.sort(list);
        for(int i=0;i<list.size();i++){
            if(i==0) list.get(i).rk = 1;
            else if(Double.compare(list.get(i).tb, list.get(i-1).tb)==0) list.get(i).rk = list.get(i-1).rk;
            else list.get(i).rk =i+1;
        }
        for(tbi x : list) System.out.println(x);
    }
}
