
package OOP_classic;

import java.util.*;

class Matrix{
    private int n,m;
    private int[][] a;
    public Matrix(int n,int m){
        this.n = n;
        this.m = m;
        this.a = new int[n][m];
    }
    public void nextMatrix(Scanner sc){
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                a[i][j] = sc.nextInt();
            }
        }
    }
    public Matrix mul(Matrix b){
        Matrix c = new Matrix(this.n,b.m);
        for(int i=0;i<this.n;i++){
            for (int j = 0; j < b.m; j++) {
                int sum = 0;
                for (int k = 0; k < this.m; k++) {
                    sum += this.a[i][k]*b.a[k][j];
                }
                c.a[i][j] = sum;
            }
        }
        return c;
    }
    @Override 
    public String toString(){
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                sb.append(a[i][j]);
                if(j<m-1) sb.append(" ");
            }
            if(i<n-1) sb.append("\n");
        }
        return sb.toString();
    }
}

public class bai1 {
    public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

    int n = sc.nextInt(), m = sc.nextInt(), p = sc.nextInt();

    Matrix a = new Matrix(n, m);

    a.nextMatrix(sc);

    Matrix b = new Matrix(m, p);

    b.nextMatrix(sc);

    System.out.println(a.mul(b));

    }
}
