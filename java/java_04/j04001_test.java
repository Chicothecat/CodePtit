import java.util.*;

class phs{
    double x1,y1,x2,y2;
    public phs(Scanner sc){
        x1 = sc.nextDouble();
        y1 = sc.nextDouble();
        x2 = sc.nextDouble();
        y2 = sc.nextDouble();
    }
    public double tong(){
        return Math.sqrt( (x1 -x2)*(x1-x2) + (y1-y2)*(y1-y2) );
    }
    @Override
    public String toString(){
        return String.format("%.4f", tong());
    }
}

public class j04001_test {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); sc.nextLine();
        
        ArrayList<phs> list = new ArrayList<>();
        
        for(int i=0;i<n;i++){
            list.add(new phs(sc));
        }
        for(phs x : list) System.out.println(x);
    }
}
