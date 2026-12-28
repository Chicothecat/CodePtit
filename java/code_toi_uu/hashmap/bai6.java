package hashmap;

import java.util.*;
import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

class k implements Comparable<k>{
    String ten,room,start,end;String ma;
    long phi;
    long day;
    DateTimeFormatter d = DateTimeFormatter.ofPattern("d/M/yyyy");
    public k(Scanner sc,int i){
        ma = String.format("KH%03d",i);
        ten = sc.nextLine();
        room = sc.nextLine();
        start = sc.nextLine();
        end = sc.nextLine();
        phi = Long.parseLong(sc.nextLine());
        day = ChronoUnit.DAYS.between(LocalDate.parse(start,d), LocalDate.parse(end,d))+1;
    }
    public long tang(){
        char c = room.charAt(0);
        if(c=='1') return 25000;
        else if(c=='2') return 34000;
        else if(c=='3') return 50000;
        else return 80000;
    }
    public long tt(){
        return day*tang() + phi;
    }
    @Override 
    public int compareTo(k o){
        int cmp = Long.compare(o.tt(),this.tt());
        if(cmp!=0) return cmp;
        return this.ma.compareTo(o.ma);
    }
    @Override 
    public String toString(){
        return String.format("%s %s %s %d %d",ma,ten,room,day,tt());
    }
}

public class bai6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();sc.nextLine();
        ArrayList<k> list = new ArrayList<>();
        for(int i=0;i<n;i++){
            list.add(new k(sc,i+1));
        }
        Collections.sort(list);
        for(k x : list) System.out.println(x);
    }
}
