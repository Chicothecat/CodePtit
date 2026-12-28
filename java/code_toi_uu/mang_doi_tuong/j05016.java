/*
Cre: Chicothecat 
 */
package mang_doi_tuong;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.*;

class ks implements Comparable<ks>{
    String ten,room,start,end,ma;
    long price,day;
    DateTimeFormatter d = DateTimeFormatter.ofPattern("d/M/yyyy");
    public ks(Scanner sc,int i){
        ma = String.format("KH%02d",i);
        ten = sc.nextLine().trim();
        room = sc.nextLine().trim();
        start = sc.nextLine().trim();
        end = sc.nextLine().trim();
        price = Long.parseLong(sc.nextLine().trim());
        day = ChronoUnit.DAYS.between(LocalDate.parse(start,d),LocalDate.parse(end,d))+1;

    }
    public long m(){
        String s = room.substring(0,1);
        if(s.equals("1")) return 25;
        else if(s.equals("2")) return 34;
        else if(s.equals("3")) return 50;
        else return 80;
    }
    public long p(){
        return day*m() + price;
    }
    
    @Override 
    public int compareTo(ks o){
        return Long.compare(o.p(),this.p());
    }
    
    @Override 
    public String toString(){
        return String.format("%s %s %s %s %d",ma,ten,room,day,p());
    }
}

public class j05016 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); sc.nextLine();
        ArrayList<ks> list = new ArrayList<>();
        for(int i=0;i<n;i++) list.add(new ks(sc,i+1));
        Collections.sort(list);
        for(ks x : list) System.out.println(x);
    }
}
