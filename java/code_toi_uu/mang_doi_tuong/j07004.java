/*
Cre: Chicothecat 
 */
package mang_doi_tuong;

import java.io.*;
import java.util.*;

public class j07004 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("DATA.in"));
        int[] cnt = new int[1001];
        for(int i=0;i<1000;i++){
            while(sc.hasNextInt()){
                int x = sc.nextInt();
                cnt[x]++;
            }
        }
        for(int i=0;i<1000;i++){
            if(cnt[i] > 0) System.out.println(i+" "+cnt[i]);
        }
        sc.close();
    }
}
