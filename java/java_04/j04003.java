import java.util.*;

class p{
    long tu,mau;
    public p(Scanner sc){
        tu = sc.nextLong();
        mau = sc.nextLong();
    }
    public long ucln(long a,long b){
        while(b!=0){
            long tmp = a%b;
            a = b;
            b = tmp;
        }
        return a;
    }
    
    public String rut_gon(){
        long uc = ucln(tu,mau);
        tu = tu/uc;
        mau = mau/uc;
        return String.format("%d/%d",tu,mau);
    }
    @Override
    public String toString(){
        return String.format("%s",rut_gon());
    }
}

public class j04003 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        p a = new p(sc);
        System.out.println(a);
    }
}
