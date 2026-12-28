import java.util.*;
import java.io.*;

public class j7007 {
    public static void main(String[] args) throws FileNotFoundException{
        Scanner sc = new Scanner(new FileInputStream("VANBAN.in"));
        
        TreeSet<String> st = new TreeSet<>();
        
        while(sc.hasNext()){
            st.add(sc.next().toLowerCase());
        }
        for(String x : st) System.out.println(x);
        
    }
}
