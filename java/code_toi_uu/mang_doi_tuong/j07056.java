/*
Cre: Chicothecat 
 */

package mang_doi_tuong;

import java.util.*;
import java.io.*;

class n implements Comparable<n>{
    String ten,ma;
    String id;
    String type;int f,l;
    long dm;
    public n(Scanner sc,int i){
        ma = String.format("KH%02d",i);
        ten = sc.nextLine();
        id = sc.nextLine();
        String[] word = id.trim().split("\\s+");
        type  = word[0];
        f = Integer.parseInt(word[1]);
        l = Integer.parseInt(word[2]);
        dm = l-f;
    }
    public String new_ten(){
        String word[] = ten.trim().toLowerCase().split("\\s+");
        String res="";
        for(int i=0;i<word.length;i++){
            res += word[i].toUpperCase().substring(0,1) + word[i].substring(1);
            if(i<word.length-1) res+=" ";
        }
        return res;
    }
    
    public long bang_gia(String a){
        if(a.equals("A")) return 100;
        else if(a.equals("B")) return 500;
        else return 200;
    }
    public long dinh_muc(){
        long ans=0;
        if (dm > bang_gia(type)) ans = bang_gia(type);
        else ans = dm;
        return ans;
    }
    public long out_dinh_muc(){
        return dm - dinh_muc();
    }
    public long price_in(){
        return dinh_muc()*450;
    }
    public long price_out(){
        return out_dinh_muc()*1000;
    }
    public long tax(){
        return price_out()*5/100;
    }
    public long res(){
        return price_in()+price_out()+tax();
    }
    @Override 
    public int compareTo(n o) {
        return Long.compare(o.res(),this.res());
    }
    @Override 
    public String toString(){
        return String.format("%s %s %d %d %d %d",ma,new_ten(),price_in(),price_out(),tax(),res());
        //return String.format("%d ",dinh_muc());
    }
}

public class j07056 {
    public static void main(String[] args) throws Exception{
        Scanner sc = new Scanner(new File("KHACHHANG.in"));
        //Scanner sc = new Scanner(new File("src/mang_doi_tuong/DATA.in"));
        int n = sc.nextInt(); sc.nextLine();
        ArrayList<n> list = new ArrayList<>();
        for(int i=0;i<n;i++) list.add(new n(sc,i+1));
        Collections.sort(list);
        for(n x : list) System.out.println(x);
    }   
}
