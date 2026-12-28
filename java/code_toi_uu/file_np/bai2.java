/*
Cre: Chicothecat 
 */
package file_np;

import java.util.*;
import java.io.*;

public class bai2 {
    public static void main(String[] args)throws Exception{
        DataInputStream os = new DataInputStream(new FileInputStream("SONGUYEN.dat"));
        TreeMap<Integer, Integer> cnt = new TreeMap<>();
        try{
            while(true){
                int n = os.readInt();
                cnt.put(n,cnt.getOrDefault(n,0)+1);
            }
        }catch (EOFException e){
            
        }
        for(int x : cnt.keySet()){
            System.out.println(x+" "+cnt.get(x));
        }
    }
}
