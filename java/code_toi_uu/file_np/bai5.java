/*
Cre: Chicothecat 
 */
package file_np;

import java.util.*;
import java.io.*;

public class bai5 {
    public static boolean snt(int n){
        if(n<2) return false;
        for(int i=2;i*i<=n;i++){
            if(n%i==0) return false;
        }
        return true;
    }
    public static void main(String[] args)throws Exception{
        ObjectInputStream os = new ObjectInputStream(new FileInputStream("DATA.in"));
        ArrayList<Integer> list = (ArrayList<Integer>) os.readObject();
        TreeMap<Integer,Integer> cnt = new TreeMap<>(Collections.reverseOrder());
        for(int x : list){
            cnt.put(x,cnt.getOrDefault(x,0)+1);
        }
        int dem=0;
        for(int x : cnt.keySet()){
            if(snt(x) && dem<10){
                dem++;
                System.out.println(x+" "+cnt.get(x));
            }
        }
    }
}
