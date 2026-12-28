
package de06;

import java.io.*;
import java.util.ArrayList;

public class bai1 {
    public static boolean snt(int n){
        if(n<2) return false;
        for(int i=2;i*i<=n;i++){
            if(n%i==0) return false;
        }
        return true;
    }
    public static void main(String[] args) throws Exception {
        ObjectInputStream os = new ObjectInputStream(new FileInputStream("DATA1.in"));
        ObjectInputStream is = new ObjectInputStream(new FileInputStream("DATA2.in"));
        ArrayList<Integer> ls1 = (ArrayList<Integer>) os.readObject();
        ArrayList<Integer> ls2 = (ArrayList<Integer>) is.readObject();
        os.close(); is.close();
        
        int[] cnt1 = new int[1000001];
        int[] cnt2 = new int[1000001];
        for(int x : ls1) cnt1[x]++;
        for(int x : ls2) cnt2[x]++;
        for(int i=0;i<500000;i++){
            int m = 1000000 - i;
            if(cnt1[i]>0 && cnt1[m]>0 && snt(i) && snt(m) && cnt2[i]==0 && cnt2[m]==0){
                System.out.println(i+" "+m);
            }
        }
    }
}
