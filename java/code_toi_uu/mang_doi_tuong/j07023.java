/*
Cre: Chicothecat 
 */
package mang_doi_tuong;

import java.util.*;
import java.io.*;

public class j07023 {
    
    public static boolean check_snt(int n){
        if(n<2) return false;
        for(int i=2;i*i<=n;i++){
            if(n%i==0) return false;
        }
        return true;
    }
    public static boolean check_stn(int n){
        int tmp = 0;
        int check = n;
        while(n>0){
            tmp = tmp*10 + n%10;
            n/=10;
        }
        return (tmp==check);
    }
    
    public static void main(String[] args) throws Exception{
        ObjectInputStream os1 = new ObjectInputStream(new BufferedInputStream(new FileInputStream("DATA1.in")));
        ObjectInputStream os2 = new ObjectInputStream(new BufferedInputStream(new FileInputStream("DATA2.in")));
        
        ArrayList<Integer> list1 = (ArrayList<Integer>) os1.readObject();
        ArrayList<Integer> list2 = (ArrayList<Integer>) os2.readObject();
        
        int[] cnt1 = new int[10001];
        int[] cnt2 = new int[10001];
        for(int x : list1) cnt1[x]++;
        for(int x : list2) cnt2[x]++;
        
        for(int i=0;i<10001;i++){
            if(check_snt(i) && check_stn(i) && cnt1[i]>0 && cnt2[i]>0){
                System.out.println(i+" "+cnt1[i]+" "+cnt2[i]);
            }
        } 
        os1.close();
        os2.close();
    }
}
