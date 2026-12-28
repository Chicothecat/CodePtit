import java.util.*;

class M{
    private int n,m;
    private int [][] a;
    public M(int n,int m){
        this.n = n;
        this.m = m;
        this.a = new int[n][m];
    }
    public void nextM(Scanner sc){
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                a[i][j] = sc.nextInt();
            }
        }
    }
    public M mul(M other){
        M c = new M(this.n, other.m);
        for(int i=0;i<this.n;i++){
            for(int j=0;j<other.m;j++){
                c.a[i][j] = 0;
                for(int k=0;k<this.m;k++){
                    c.a[i][j] += this.a[i][k] * other.a[k][j];
                }
            }
        }
        return c;
    }
    @Override 
    public String toString(){
        StringBuilder sb = new StringBuilder();
            for(int i=0;i<n;i++){
                for(int j=0;j<m;j++){
                    sb.append(a[i][j]).append(" ");
                }
                sb.append("\n");
            }
            return sb.toString();
    }
}

public class j04016 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(), m = sc.nextInt(), p = sc.nextInt();
        M a = new M (n,m);
        a.nextM(sc);
        M b = new M(m,p);
        b.nextM(sc);
        System.out.println(a.mul(b));
    } 
}
