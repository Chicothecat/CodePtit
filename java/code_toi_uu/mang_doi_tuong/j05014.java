/*
Cre: Chicothecat 
 */
package mang_doi_tuong;

import java.util.*;

class gv implements Comparable<gv>{
    String ma,ten,id;
    double gpa1,gpa2; // gpa1 * 2
    public gv(Scanner sc,int i){
        ma = String.format("GV%02d",i);
        ten = sc.nextLine();
        id = sc.nextLine();
        gpa1 = Double.parseDouble(sc.nextLine());
        gpa2 = Double.parseDouble(sc.nextLine());
    }
    public double diem(){ 
        return gpa1*2 + gpa2;
    }
    public double xet_tuyen(){
        String s = id.substring(1,2);
        if(s.equals("1")) return diem()+2.0;
        else if(s.equals("2")) return diem()+1.5;
        else if(s.equals("3")) return diem()+1.0;
        else return diem()+0.0;
    }
    public String m(){
        String s = id.substring(0,1);
        if(s.equals("A")) return "TOAN";
        else if(s.equals("B")) return "LY";
        else return "HOA";
    }
    public String tt(){
        if(xet_tuyen()>=18) return "TRUNG TUYEN";
        else return "LOAI";
    }
    @Override
    public int compareTo(gv o){
        return Double.compare(o.xet_tuyen(),this.xet_tuyen());
    }
    @Override 
    public String toString(){
        return String.format("%s %s %s %.1f %s",ma,ten,m(),xet_tuyen(),tt());
    }
}

public class j05014 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); sc.nextLine();
        ArrayList<gv> list = new ArrayList<>();
        for(int i=0;i<n;i++) list.add(new gv(sc,i+1));
        Collections.sort(list);
        for(gv x : list) System.out.println(x);
    }
}
