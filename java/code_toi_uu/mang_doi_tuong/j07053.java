/*
Cre: Chicothecat 
 */
package mang_doi_tuong;

import java.util.*;
import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

class xt{
    String ma,ten,dob;
    double lt,th,diem;
    long year;
    DateTimeFormatter d = DateTimeFormatter.ofPattern("d/M/yyyy");
    public xt(Scanner sc,int i){
        ma = String.format("PH%02d",i);
        ten = sc.nextLine();
        dob = sc.nextLine().trim();
        lt = Double.parseDouble(sc.nextLine().trim());
        th = Double.parseDouble(sc.nextLine().trim());
        diem = (th+lt)/2;
        year = 2021 - LocalDate.parse(dob.trim(),d).getYear();
    }
    public double dt(){
        if(lt >=8 && th >=8) return 1;
        else if(lt >=7.5 && th >=7.5) return 0.5;
        else return 0;
    }
    public int xt(){
        return (int) Math.min(10,Math.round(diem+dt()));
    }
    public String tt(){
        if(xt() >=9) return "Xuat sac";
        else if(xt()>=8) return "Gioi";
        else if(xt()>=7) return "Kha";
        else if(xt()>=5) return "Trung binh";
        else return "Truot";
    }
    public String name(){
        String[] word = ten.toLowerCase().trim().split("\\s+");
        String res="";
        for(int i=0;i<word.length;i++){
            res += word[i].substring(0,1).toUpperCase() + word[i].substring(1);
            if(i<word.length-1) res+=" ";
        }
        return res;
    }
    @Override 
    public String toString(){
        // return String.format("%s %s %d %d %s",ma,name(),year,xt(),tt());
        return String.format("%s %s %d %d %s",ma,name(),year,xt(),tt());
    }
}

public class j07053 {
    public static void main(String[] args) throws Exception {
        //Scanner sc = new Scanner(new File("src/mang_doi_tuong/DATA.in"));
         Scanner sc = new Scanner(new File("XETTUYEN.in"));
        int n = sc.nextInt(); sc.nextLine();
        ArrayList<xt> list = new ArrayList<>();
        for(int i=0;i<n;i++) list.add(new xt(sc,i+1));
        for(xt x : list) System.out.println(x);
    }
}

