import java.util.*;

class ch {
    String  ten,ma;
    long gia,sluong;
    public ch(Scanner sc){
        ten = sc.nextLine();
        ma = sc.nextLine();
        gia = Long.parseLong(sc.nextLine());
        sluong = Long.parseLong(sc.nextLine());
    }
    public long tong(){
        return gia*sluong;
    }
    public String id(){
        return ma.substring(4,5);
    }
    public String stt(){
        return ma.substring(1,4);
    }
    public long sale(){
        if(id().equals("1")) return tong()*50/100;
        else return tong()*30/100;
    }
    public long money(){
        return tong() - sale();
    }
    @Override
    public String toString(){
        return ten+" "+ma+" "+stt()+" "+sale()+" "+money();
    }
}

public class j05052 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); sc.nextLine();
        ArrayList<ch> list = new ArrayList<>();
        for(int i=0;i<n;i++){
            list.add(new ch(sc));
        }
        for(ch x : list) System.out.println(x);
    }
}
