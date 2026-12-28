import java.util.*;
import java.io.*;

class kh{
    String ma_kh;
    String ten,gender,dob,dc;
    static int stt = 1;
    public kh(Scanner sc,int stt ){
        ma_kh = String.format("KH%03d",stt);
        ten = sc.nextLine();
        gender = sc.nextLine();
        dob = sc.nextLine();
        dc = sc.nextLine();
    }
}
class mh {
    String ma_mh;
    String loai,dvi;
    long gia_mua,gia_ban;
    static int stt = 1;
    public mh(Scanner sc,int stt){
        ma_mh = String.format("MH%03d",stt);
        loai = sc.nextLine();
        dvi = sc.nextLine();
        gia_mua = Long.parseLong(sc.nextLine());
        gia_ban = Long.parseLong(sc.nextLine());
        
    }
}

class hd {
    String ma_hd;
    String id_1,id_2;
    int sluong;
    static int stt;
    kh a;
    mh b;
    public hd(Scanner sc,int stt){
        ma_hd = String.format("HD%03d",stt);
        id_1 = sc.next();
        id_2 = sc.next();
        sluong = sc.nextInt();
    }
    public long tong(){
        return b.gia_ban*sluong ;
    }
    @Override
    public String toString(){
        return ma_hd+" "+a.ten+" "+a.dc+" "
                +b.loai+" "+b.dvi+" "+
                b.gia_mua +" "+b.gia_ban+" "+sluong+" "+tong();
    }
}

public class j06009 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc1= new Scanner(new FileInputStream("KH.in"));
        Scanner sc2= new Scanner(new FileInputStream("MH.in"));
        Scanner sc3= new Scanner(new FileInputStream("HD.in"));
        
        int n = sc1.nextInt();sc1.nextLine();
        HashMap<String,kh> map1 = new HashMap<>();   
        for(int i=0;i<n;i++){
            kh a = new kh(sc1,i+1);
            map1.put(a.ma_kh,a);
        }
        
        int m = sc2.nextInt();sc2.nextLine();
        HashMap<String,mh> map2 = new HashMap<>();
        for(int i=0;i<m;i++){
            mh b = new mh(sc2,i+1);
            map2.put(b.ma_mh,b);
        }
        
        int k = sc3.nextInt();sc3.nextLine();
        ArrayList<hd> list = new ArrayList<>();
        for(int i=0;i<k;i++){
            hd z = new hd(sc3,i+1);
            z.a = map1.get(z.id_1);
            z.b = map2.get(z.id_2);
            list.add(z);
        }
        for(hd x : list) System.out.println(x);        
    }
}   
    