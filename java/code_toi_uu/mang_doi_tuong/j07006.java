/*
Cre: Chicothecat 
 */
package mang_doi_tuong;

import java.io.*;
import java.util.*;

public class j07006 {
    public static void main(String[] args) throws Exception {
        ObjectInputStream os = new ObjectInputStream(new FileInputStream("DATA.in"));
        ArrayList<Integer> list = (ArrayList<Integer>) os.readObject();
        int[] cnt = new int[1000001];
        for(int x : list){
            cnt[x]++;
        }
        for(int i=0;i<1000000;i++){
            if(cnt[i]>0){
                System.out.println(i+" "+cnt[i]);
            }
        }
    }
}
