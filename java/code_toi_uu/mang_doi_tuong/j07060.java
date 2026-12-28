/*
Cre: Chicothecat 
 */
package mang_doi_tuong;

import java.util.*;
import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

class mt{
    String ma_mon,ten_mon,hthuc;
    public mt(Scanner sc){
        ma_mon = sc.nextLine();
        ten_mon = sc.nextLine();
        hthuc = sc.nextLine();
    }
}
class ct{
    String ngay,gio,id_phong;
    public ct(Scanner sc){
        ngay = sc.nextLine();
        gio = sc.nextLine();
        id_phong = sc.nextLine();
    }
}
// sirt theo tgian lich + ma ca thi 
class lt implements Comparable<lt>{
    String ma_ca,ma_mon,ma_nhom;
    long sv;
    mt a; ct b;
    public lt(String ma_ca,String ma_mon,String ma_nhom,long sv,mt a,ct b){
        this.ma_ca = ma_ca;
        this.ma_mon = ma_mon;
        this.ma_nhom = ma_nhom;
        this.sv = sv;
        this.a = a;
        this.b = b;
    }
    public LocalDate time(){ // LocalDate bieu dien dang giong String 
        DateTimeFormatter d = DateTimeFormatter.ofPattern("d/M/yyyy");
        return LocalDate.parse(b.ngay,d);
    }
    @Override 
    public int compareTo(lt o){
        int cmp = this.time().compareTo(o.time());
        if(cmp!=0) return cmp;
        cmp = this.b.gio.compareTo(o.b.gio);
        if(cmp!=0) return cmp;
        return this.ma_ca.compareTo(o.ma_ca);
    }
    @Override 
    public String toString(){
        return String.format("%s %s %s %s %s %d",b.ngay,b.gio,b.id_phong,a.ten_mon,ma_nhom,sv);
    }
}

public class j07060 {
    public static void main(String[] args) throws Exception{
        Scanner sc1 = new Scanner(new File("MONTHI.in"));
        //Scanner sc1 = new Scanner(new File("src/mang_doi_tuong/MONTHI.in"));
        
        Scanner sc2 = new Scanner(new File("CATHI.in"));
        //Scanner sc2 = new Scanner(new File("src/mang_doi_tuong/CATHI.in"));
        
        Scanner sc3 = new Scanner(new File("LICHTHI.in"));
        //Scanner sc3 = new Scanner(new File("src/mang_doi_tuong/LICHTHI.in"));
        // Mon Thi
        int n = sc1.nextInt(); sc1.nextLine();
        HashMap<String,mt> map1 = new HashMap<>();
        for (int i = 0; i < n; i++) {
            mt a = new mt(sc1);
            map1.put(a.ma_mon, a);
        }
        // Ca Thi 
        int m = sc2.nextInt(); sc2.nextLine();
        HashMap<String,ct> map2 = new HashMap<>();
        for (int i = 0; i < m; i++) {
            ct b = new ct(sc2);
            String ma_ca = String.format("C%03d",i+1);
            map2.put(ma_ca, b);
        }
        // Lich Thi noi chieu 
         int k = sc3.nextInt(); sc3.nextLine();
         ArrayList<lt> list = new ArrayList<>();
         for(int i=0;i<k;i++){
             String ma_ca = sc3.next();
             String ma_mon = sc3.next();
             String ma_nhom = sc3.next();
             long sv = sc3.nextLong();
             mt a = map1.get(ma_mon);
            ct b = map2.get(ma_ca);
            
            list.add(new lt(ma_ca,ma_mon,ma_nhom,sv,a,b));
         }
        Collections.sort(list);
        for(lt x : list) System.out.println(x);
    }
}
