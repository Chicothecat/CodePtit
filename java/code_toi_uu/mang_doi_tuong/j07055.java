/*
Cre: Chicothecat 
 */
package mang_doi_tuong;

import java.util.*;
import java.io.*;

class d implements Comparable<d>{
    String ten,ma;
    double gpa1,gpa2,gpa3;
    double xet;
    public d(Scanner sc,int i){
        ma = String.format("SV%02d",i);
        ten = sc.nextLine();
        gpa1 = Double.parseDouble(sc.nextLine());
        gpa2 = Double.parseDouble(sc.nextLine());
        gpa3 = Double.parseDouble(sc.nextLine());
        xet = gpa1*25/100 + gpa2*35/100 + gpa3*40/100;
    }
    public String chuan_ten(){
        String[] word = ten.trim().toLowerCase().split("\\s+");
        String res="";
        for(int i=0;i<word.length;i++){
            res += word[i].substring(0,1).toUpperCase() + word[i].substring(1);
            if(i<word.length-1) res += " ";
        }
        return res;
    }
    public String tt(){
        if(xet>=8) return "GIOI";
        else if(xet >= 6.5) return "KHA";
        else if(xet >= 5) return "TRUNG BINH";
        else return "KEM";
    }
    @Override
    public int compareTo(d o){
        return Double.compare(o.xet,this.xet);
    }
    @Override 
    public String toString(){
        return String.format("%s %s %.2f %s",ma,chuan_ten(),xet,tt());
    }
}

public class j07055 {
    public static void main(String[] args) throws Exception{
        Scanner sc = new Scanner(new File("BANGDIEM.in"));
        //Scanner sc = new Scanner(new File("src/mang_doi_tuong/DATA.in"));
        int n = sc.nextInt(); sc.nextLine();
        ArrayList<d> list = new ArrayList<>();
        for(int i=0;i<n;i++) list.add(new d(sc, i+1));
        Collections.sort(list);
        for(d x : list) System.out.println(x);
    }
}
