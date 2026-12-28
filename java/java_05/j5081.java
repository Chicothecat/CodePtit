import java.util.*;

class mhang{
    private String ma,ten,dvi;
    private long buy,sell;
    private int id;

    public mhang(int id, String ten, String dvi, long buy, long sell){
        this.id = id;
        this.ma = String.format("MH%03d", id);
        this.ten = ten;
        this.dvi = dvi;
        this.buy = buy;
        this.sell = sell;
    }

    public String get_ma(){
        return ma;
    }

    public long getLoiNhuan(){
        return sell - buy;
    }

    public int getId(){
        return id;
    }

    @Override
    public String toString(){
        return ma+" "+ten+" "+dvi+" "+buy+" "+sell+" "+getLoiNhuan();
    }
}

public class j5081 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();

        ArrayList<mhang> list = new ArrayList<>();

        for(int i=0;i<n;i++){
            String ten = sc.nextLine();
            String dvi = sc.nextLine();
            long buy = Long.parseLong(sc.nextLine());
            long sell = Long.parseLong(sc.nextLine());

            list.add(new mhang(i+1,ten,dvi,buy,sell));
        }

        list.sort((a,b)->{
            if(b.getLoiNhuan() != a.getLoiNhuan()){
                return Long.compare(b.getLoiNhuan(), a.getLoiNhuan());
            }
            return Integer.compare(a.getId(), b.getId());
        });

        for(mhang x : list){
            System.out.println(x);
        }
    }
}