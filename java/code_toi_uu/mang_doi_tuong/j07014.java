/*
Cre: Chicothecat 
 */
package mang_doi_tuong;

import java.io.*;
import java.util.*;

class WordSet {
    TreeSet<String> set;
    WordSet(String filename) throws IOException {
        set = new TreeSet<>();
        Scanner sc = new Scanner(new File(filename));
        
        while(sc.hasNext()){
            String s = sc.next().toLowerCase(Locale.ROOT);
            set.add(s);
        }
        sc.close();
        
    }
    WordSet(){
        set = new TreeSet<>();
    }
    WordSet union(WordSet other){
        WordSet res  = new WordSet();
        
        res.set.addAll(this.set);
        res.set.addAll(other.set);
        return res;
    }
    WordSet intersection(WordSet other) {
        WordSet res = new WordSet();

        res.set.addAll(this.set);
        res.set.retainAll(other.set);

        return res;
    }
    @Override
    public String toString() {
        return String.join(" ", set);
    }
}

public class j07014 {
    public static void main(String[] args) throws Exception {
        WordSet s1 = new WordSet("DATA1.in");
        WordSet s2 = new WordSet("DATA2.in");
        System.out.println(s1.union(s2));
        System.out.println(s1.intersection(s2));
    }
}
