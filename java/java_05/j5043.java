import java.util.*;

class gv {
    String ten,chuc,ma;
    long luongcb,ngay;
    public gv(Scanner sc,int id){
        ma = String.format("NV%02d",id);
        ten = sc.nextLine();
        chuc = sc.nextLine();
        luongcb = Long.parseLong(sc.nextLine());
        ngay = Long.parseLong(sc.nextLine());
    }
    public long luong(){
        return luongcb * ngay;
    }
    public long phu_cap(){
        if(chuc.equals("GD")) return 500;
        else if(chuc.equals("PGD")) return 400;
        else if(chuc.equals("TP")) return 300;
        else if(chuc.equals("KT")) return 250;
        else return 100;
    }
    public long tam_ung(){
        if(phu_cap()+ luong()*2.0/3.0 < 25000)
            return Math.round(((phu_cap()+luong()) * 2.0/3.0)/1000)*1000;
        else return 25000;
    }
public long con_lai(){
        return luong() + phu_cap() - tam_ung();
    }
    @Override
    public String toString(){
        return ma+" "+ten+" "+phu_cap()+" "+luong()+
                " "+tam_ung()+" "+con_lai();
    }
}

public class j5043 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); sc.nextLine();
        ArrayList<gv> list = new ArrayList<>();
        
        for(int i=0;i<n;i++){
            list.add(new gv(sc,i+1));
        }
        for(gv x : list) System.out.println(x);
    }
}
