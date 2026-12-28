import java.util.*;

class kho{
    String ten,ma;
    int sluong;
    long gia;
    static int k = 1;
    public String id(){
        String[] word = ma.toUpperCase().split("\\s+");
        String id1 = word[0];
        String id2 = word[1];
        return String.format(id1.substring(0,1)+id2.substring(0,1));
    }
    
    public kho(Scanner sc,int k){
        String cd = id();
        ma = cd+String.format("%02d",k);
        ten = sc.nextLine();
        sluong = Integer.parseInt(sc.nextLine());
        gia = Long.parseLong(sc.nextLine());
    }
    
    public long money(){
        return sluong * gia;
    }
    public long chiet_khau(){
        if(sluong > 10) return money()*5/100;
        else if(sluong >=8 && sluong <=10) return money()*5/100;
        else if(sluong >=5 && sluong <= 8) return money()*1/100;
        else return money()*0;
    }
    public long price(){
        return money()-chiet_khau();
    }
    @Override
    public String toString(){
        return ma +" "+ten+" "+chiet_khau()+" "+price();
    }
}

public class j05046 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();sc.nextLine();
        ArrayList<kho> list = new ArrayList<>();
        for(int i=0;i<n;i++){
            list.add(new kho(sc,i));
        }
        for(kho x : list) System.out.println(x);
    }
}
