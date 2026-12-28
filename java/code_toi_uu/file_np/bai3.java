/*
Cre: Chicothecat 
 */
package file_np;

import java.util.*;
import java.io.*;

public class bai3 {
    
    public static boolean snt(int n){
        if(n<2) return false;
        for(int i=2;i*i<=n;i++){
            if(n%i==0) return false;
        }
        return true;
    }
    
    public static void main(String[] args)throws Exception{
        ObjectInputStream os = new ObjectInputStream(new FileInputStream("SONGUYEN.in"));
        ArrayList<Integer> list = (ArrayList<Integer>) os.readObject();
        TreeSet<Integer> set = new TreeSet<>();
        for(int x : list){
            set.add(x);
        }
        int[]cnt = new int[100001];
        for(int x : list){
            if(snt(x)) cnt[x]++;
        }
        for(int x : set){
            if(snt(x))
            System.out.println(x+" "+cnt[x]);
        }
    }
}
