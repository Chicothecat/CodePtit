/*
Cre: Chicothecat 
 */
package file_np;

import java.util.*;
import java.io.*;

public class bai4 {
    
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
        
        ArrayList<Integer> list1 = (ArrayList<Integer>) os.readObject();
        ArrayList<Integer> list2 = (ArrayList<Integer>) is.readObject();
        
        TreeMap<Integer,Integer> mp1 = new TreeMap<>();
        TreeMap<Integer,Integer> mp2 = new TreeMap<>();
        
        for(int x : list1){
            mp1.put(x,mp1.getOrDefault(x,0)+1);
        }
        for(int x : list2){
            mp2.put(x,mp2.getOrDefault(x,0)+1);
        }
        
        for(int x : mp1.keySet()){
            if(mp2.containsKey(x) && snt(x)){
                System.out.println(x+" "+mp1.get(x)+" "+mp2.get(x));
            }
        }
    }
}
