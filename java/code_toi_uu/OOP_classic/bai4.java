
package OOP_classic;

import java.util.*; 

class IntSet{
    private final TreeSet<Integer> data = new TreeSet<>();
    public IntSet(){
        
    }
    public IntSet(int[] a){
        if(a!= null){
            for(int x : a) data.add(x);
        }
    }
    public IntSet union(IntSet b){
        IntSet res = new IntSet();
        res.data.addAll(this.data);
        res.data.addAll(b.data);
        return res;
    }
    public IntSet intersection(IntSet b){
        IntSet res = new IntSet();
        res.data.addAll(this.data);
        res.data.retainAll(b.data);
        return res;
    }
    @Override 
    public String toString(){
        if(data.isEmpty()) return "EMPTY";
        StringBuilder sb = new StringBuilder();
        for(int x : data){
            if(sb.length()>0) sb.append(' ');
            sb.append(x);
        }
        return sb.toString();
    }
}
public class bai4 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt(), m = sc.nextInt();

        int[] x = new int[n], y = new int[m];

        for (int i = 0; i < n; i++) x[i] = sc.nextInt();

        for (int i = 0; i < m; i++) y[i] = sc.nextInt();

        IntSet a = new IntSet(x);

        IntSet b = new IntSet(y);

        System.out.println(a.union(b));

        System.out.println(a.intersection(b));

    }
}
