
package OOP_classic;

import java.util.*;

class Fraction{
    private long a,b;
    public Fraction(long a, long b) {
        if(b<0){
            a = -a;
            b = -b;
        }
        if(a==0){
            this.a = 0;
            this.b = 1;
            return;
        }
        long g = gcd(Math.abs(a),Math.abs(b));
        this.a = a/g;
        this.b = b/g;
    }
    public long gcd(long a,long b){
        while(b>0){
            long tmp = a % b;
            a = b;
            b = tmp;
        }
        return a;
    }
    public Fraction add(Fraction o){
        long newtu = (this.a*o.b + o.a*this.b);
        long newmau = (this.b*o.b);
        return new Fraction(newtu,newmau);
    }
    
    public Fraction mul(Fraction o){
        long newtu = this.a*o.a;
        long newmau = this.b*o.b;
        return new Fraction(newtu,newmau);
    }
    @Override 
    public String toString(){
        return a+"/"+b;
    }
}

public class bai3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        long a = sc.nextLong(), b = sc.nextLong();

        long c = sc.nextLong(), d = sc.nextLong();

        Fraction p = new Fraction(a, b);

        Fraction q = new Fraction(c, d);

        System.out.println(p.add(q));

        System.out.println(p.mul(q));

    }
}
