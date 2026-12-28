import java.util.*;

class phanso {
    double x1,x2,y1,y2;
    public phanso(Scanner sc){
        x1 = sc.nextDouble();
        y1 = sc.nextDouble();
        x2 = sc.nextDouble();
        y2 = sc.nextDouble();
    }
    public double do_dai(){
        return Math.sqrt((x2-x1)*(x2-x1) + (y2-y1)*(y2-y1));
    }
    @Override
    public String toString(){
        return String.format("%.4f", (double) do_dai());
    }
}

public class j004001 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();sc.nextLine();
        ArrayList<phanso> list = new ArrayList<>();
        for(int i=0;i<n;i++){
            list.add(new phanso(sc));
        }
        for(phanso x : list) System.out.println(x);
    }
}
