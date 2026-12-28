import java.util.*;

class hang{
    String ma,ten;
    long gia1, gia2;
    public hang(Scanner sc){
        ma = sc.nextLine();
        ten = sc.nextLine();
        gia1 = Long.parseLong(sc.nextLine());
        gia2 = Long.parseLong(sc.nextLine());
    }
}

class hoa_don {
    String id;
    int sluong;
    hang a;
    static int stt;
    public hoa_don(Scanner sc, int stt){
        id = sc.next();
        sluong = sc.nextInt();
        id += "-"+String.format("%03d",stt);
    }
    public long price(){
        if(id.charAt(2)=='1') return a.gia1;
        else return a.gia2;
    }
    public long tong(){
        return price()*sluong;
    }
    public long sale(){
        if(sluong >=150) return tong()*50/100;
        else if(sluong >= 100) return tong()*30/100;
        else if(sluong >=50) return tong()*15/100;
        else return 0;
    }
    public long paid(){
        return tong()-sale();
    }
    @Override
    public String toString(){
        return id+" "+a.ten+" "+sale()+" "+paid();
    }
}

public class j06001 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); sc.nextLine();
        HashMap<String,hang> map = new HashMap <>();
        
        for(int i=0;i<n;i++){
            hang x = new hang(sc);
            map.put(x.ma,x);
        }
        
        int m = sc.nextInt(); sc.nextLine();
        ArrayList<hoa_don> list = new ArrayList<>();
        
        for(int i=0;i<m;i++){
            hoa_don y = new hoa_don(sc,i+1);
            y.a = map.get(y.id.substring(0,2));
            
            list.add(y);
        }
        for(hoa_don c : list) System.out.println(c);
    }
}
