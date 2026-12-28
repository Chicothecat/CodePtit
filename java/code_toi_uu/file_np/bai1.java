/*
Cre: Chicothecat 
 */
package file_np;

import java.util.*;
import java.io.*;

public class bai1 {
    public static void main(String[] args) throws Exception{
        ObjectInputStream os = new ObjectInputStream(new FileInputStream("DATA.in"));
        ArrayList<String> list = (ArrayList<String>) os.readObject();
        long sum=0;
        for(String x : list){
            String[] word = x.trim().split("\\s+");
  
            for(int i=0;i<word.length;i++){
                try{
                    int n = Integer.parseInt(word[i]);
                    sum += n;
                    
                }catch(NumberFormatException e){
                    
                }
            }
        }
        System.out.println(sum);
    }
}
