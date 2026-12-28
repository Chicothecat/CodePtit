import java.util.*;


class hcn {
    int d,r;
    String color;
    public hcn(Scanner sc){
        d = sc.nextInt();
        r = sc.nextInt();
        color = sc.next();
    }
    public int chu_vi(){
        return (d+r)*2;
    }
    public int dien_tich(){
        return d*r;
    }
    public String ten(){
        String s = color.toLowerCase();
        String res="";
        res = s.substring(0,1).toUpperCase()+s.substring(1);
        return res;
    }
    @Override 
    public String toString(){
        if(d== (int) d && r == (int) r && d > 0 && r > 0)
            return chu_vi()+" "+dien_tich()+" "+ten();
        else 
            return "INVALID";
    }
}

public class j04001 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        hcn a = new hcn(sc);
        System.out.println(a);
    }
}
