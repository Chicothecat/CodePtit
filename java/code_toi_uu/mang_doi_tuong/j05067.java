/*
Cre: Chicothecat 
 */
package mang_doi_tuong;

import java.util.*;
import java.io.*;

class xang{
    String ma;
    long sluong;
    public xang(Scanner sc){
        ma = sc.next();
        sluong = Long.parseLong(sc.next());
    }
    public String qg(){
        String s = ma.substring(3);
        if(s.equals("BP")) return "British Petro";
        else if (s.equals("ES")) return "Esso";
        else if (s.equals("SH")) return "Shell";
        else if (s.equals("CA")) return "Castrol";
        else if (s.equals("MO")) return "Mobil";
        else return "Trong Nuoc";
    }
    public long don_gia(){
        char c = ma.charAt(0);
        if(c=='X') return 128000;
        else if(c=='D') return 11200;
        else return 9700;
    }
    public long tong(){
        return sluong*don_gia();
    }
    public long thue(){
        String s = ma.substring(3);
        if(s.equals("TN")) return 0;
        else{
            char c = ma.charAt(0);
            if(c=='X') return tong()*3/100;
            else if(c=='D') return tong()*35/1000;
            else return tong()*2/100;
        }
    }
    public long tt(){
        return tong() + thue();
    }
    @Override
    public String toString(){
         return String.format("%s %s %d %d %d",ma,qg(),don_gia(),thue(),tt());
        //return String.format("%s %s",ma,qg());
    }
}

public class j05067 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); sc.nextLine();
        ArrayList<xang> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            list.add(new xang(sc));
        }
        for(xang x :list) System.out.println(x);
    }
}
