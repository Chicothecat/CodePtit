import java.util.*;
import java.io.*;


public class Main {
    
    public static boolean snt(int n){
        if(n<2) return false;
        for(int i=2;i*i<=n;i++){
            if(n%i==0) return false;
        }
        return true;
    }
    
    public static void main(String[] args) throws IOException, ClassNotFoundException{
        ObjectInputStream os = new ObjectInputStream(
            new BufferedInputStream(
                new FileInputStream("DATA.in"))
        );
        ArrayList<Integer> list = (ArrayList<Integer>) os.readObject();
        int[] cnt = new int[1000001];
        
        for(int x : list){
            cnt[x]++;
        }
        int dem=0;
        for(int i = 1000000;i>=2;i--){
            if(snt(i) && cnt[i] > 0){
                dem++;
                System.out.println(i+" "+cnt[i]);
                if(dem==10) break;
            }
        }
    }
}
