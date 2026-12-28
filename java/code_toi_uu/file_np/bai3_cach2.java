/*
Cre: Chicothecat 
 */
package file_np;

import java.io.*;
import java.util.*;

public class bai3_cach2 {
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
        
        TreeMap<Integer,Integer> set = new TreeMap<>();
        for(int x : list){
            set.put(x,set.getOrDefault(x,0)+1);
        }
        for(int x : set.keySet()){
            if(snt(x)){
                System.out.println(x+" "+set.get(x));
            }
        }
    }
}
