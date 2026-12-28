/*
Cre: Chicothecat 
 */
package file_np;

import java.util.*;
import java.io.*;

public class bai6 {
    
    public static boolean stn(int n){
        int tmp = n;
        int ans = 0;
        while(n>0){
            ans = ans*10 + n%10;
            n/=10;
        }
        return (tmp==ans);
    }
    
    public static void main(String[] args) throws Exception {
        ObjectInputStream os = new ObjectInputStream(new FileInputStream("DATA1.in"));
        ObjectInputStream is = new ObjectInputStream(new FileInputStream("DATA2.in"));
        
        ArrayList<Integer> l1 = (ArrayList<Integer>) os.readObject();
        ArrayList<Integer> l2 = (ArrayList<Integer>) is.readObject();
        
        
        
    }
}
