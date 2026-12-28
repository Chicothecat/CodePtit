
package OOP_classic;

import java.util.*;
import java.io.*;

class Matrix {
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
                a[i][j]= sc.nextInt();
            }
        }
    }
    public Matrix transpose(){
        Matrix b = new Matrix(m, n);
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                b.a[j][i] = a[i][j];
            }
        }
        return b;
    }
    public Matrix mul(Matrix o){
        Matrix b = new Matrix(this.n,o.m);
        for (int i = 0; i < this.n; i++) {
            for (int j = 0; j < o.m; j++) {
                int sum=0;
                for (int k = 0; k < this.m; k++) {
                    sum += this.a[i][k]*o.a[k][j];
                }
                b.a[i][j] = sum;
            }
        }
        return b;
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

public class bai2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt(), m = sc.nextInt();

        Matrix a = new Matrix(n, m);

        a.nextMatrix(sc);

        Matrix t = a.transpose();

        System.out.println(a.mul(t));

    }
}
