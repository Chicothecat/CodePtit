/*
Cre: Chicothecat 
 */
package de8;

import java.util.*;
import java.io.*;

public class de1 {
    
    public static boolean snt(int n){
        if(n<2) return false;
        for(int i=2;i*i<=n;i++){
            if(n%i==0) return false;
        }
        return true;
    }
    
    public static void main(String[] args) throws Exception{
        ObjectInputStream os1 = new ObjectInputStream(new FileInputStream("DATA1.in"));
        ObjectInputStream os2 = new ObjectInputStream(new FileInputStream("DATA2.in"));
        ArrayList<Integer> list1 = (ArrayList<Integer>) os1.readObject();
        ArrayList<Integer> list2 = (ArrayList<Integer>) os2.readObject();
        int[] cnt1 = new int[1000001];
        int[] cnt2 = new int[1000001];
        for(int x : list1) cnt1[x]++;
        for(int x : list2) cnt2[x]++;
        for(int i=2;i<500000;i++){
            int m = 1000000 - i;
            if(cnt1[i] > 0 && cnt1[m] > 0 && cnt2[i] == 0 && cnt2[m] == 0 && snt(i) && snt(m)){
                System.out.println(i + " " + m);
            }
        }
    }
}
