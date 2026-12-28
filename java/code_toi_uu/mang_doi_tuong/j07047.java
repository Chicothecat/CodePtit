/*
Cre: Chicothecat 
 */
package mang_doi_tuong;

import java.io.*;
import java.time.format.DateTimeFormatter;
import java.time.*;
import java.time.temporal.ChronoUnit;
import java.util.*;

class kh implements Comparable<kh>{
    String ma,ten,room,start,end;
    long day;
    DateTimeFormatter d = DateTimeFormatter.ofPattern("d/M/yyyy");
    public kh(Scanner sc,int i){
        ma = String.format("KH%02d",i);
        ten = sc.nextLine();
        room = sc.nextLine();
        start = sc.nextLine();
        end = sc.nextLine();
        day = ChronoUnit.DAYS.between(LocalDate.parse(start,d),LocalDate.parse(end,d));
    }
    @Override
    public int compareTo(kh o){
        return Long.compare(o.day,this.day);
    }
    @Override
    public String toString(){
        return String.format("%s %s %s %d",ma,ten,room,day);
    }
}

public class j07047 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("KHACH.in"));
        int n = sc.nextInt(); sc.nextLine();
        ArrayList<kh> list = new ArrayList<>();
        for(int i=0;i<n;i++) list.add(new kh(sc,i+1));
        Collections.sort(list);
        for(kh x : list) System.out.println(x);
    }
}
