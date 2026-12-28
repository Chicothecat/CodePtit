/*
Cre: Chicothecat 
 */
package mang_doi_tuong;

import java.util.*;
import java.io.*;

class mh implements Comparable<mh>{
    String ma,ten,nhom;
    double mua,ban;
    double profit;
    public mh(Scanner sc,int i){
        ma = String.format("MH%02d",i);
        ten = sc.nextLine().trim();
        nhom = sc.nextLine().trim();
        mua = Double.parseDouble(sc.nextLine());
        ban = Double.parseDouble(sc.nextLine());
        profit = ban - mua;
    }
    @Override 
    public int compareTo(mh o){
        return Double.compare(o.profit, this.profit);
    }
    @Override
    public String toString(){
         return String.format("%s %s %s %.2f",ma,ten,nhom,profit);
        //return String.format("%s",ma);
    }
}

public class j07050 {
    public static void main(String[] args) throws Exception{
        //Scanner sc = new Scanner(new File("src/mang_doi_tuong/DATA.in"));
          Scanner sc = new Scanner(new File("MATHANG.in"));
        int n = sc.nextInt(); sc.nextLine();
        ArrayList<mh> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            list.add(new mh(sc,i+1));
        }
        Collections.sort(list);
        for(mh x : list) System.out.println(x);
    }
}
