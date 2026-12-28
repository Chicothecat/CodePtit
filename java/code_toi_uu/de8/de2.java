package de8;

import java.util.*;
import java.io.*;

class Matrix{
    private int n,m;
    private int[][] a;
    public Matrix(int n,int m){
        this.n = n; 
        this.m = m;
        this.a = new int[n][m];
    }
    public void nextMatrix(Scanner sc){
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                a[i][j] = sc.nextInt();
            }
        }
    }
    
    public Matrix trans(){
        Matrix res = new Matrix(m,n);
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                res.a[j][i] = this.a[i][j];
            }
        }
        return res;
    }
    
    public Matrix mul(Matrix o){
        Matrix c = new Matrix(this.n,o.m);
        for(int i=0;i<this.n;i++){
            for (int j = 0; j < o.m; j++) {
                c.a[i][j] = 0;
                for (int k = 0; k < this.m; k++) {
                    c.a[i][j] += this.a[i][k] * o.a[k][j];
                }
            }
        }
        return c;
    }
    @Override 
    public String toString(){
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                sb.append(a[i][j]).append(" ");
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}

public class de2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-->0){
            int n = sc.nextInt(), m = sc.nextInt();
            Matrix a = new Matrix(n,m);
            a.nextMatrix(sc);
            Matrix b = a.trans();
            System.out.println(a.mul(b));
        }
    }
}
