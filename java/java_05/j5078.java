import java.util.*;

class PhongBan{
    private String ma_phong, ten_phong;
    public PhongBan(String ma_phong, String ten_phong){
        this.ma_phong = ma_phong;
        this.ten_phong = ten_phong;
    }
    public String getTenPhong(){
        return ten_phong;
    }
}
class NhanVien{
    private String ma, ten;
    private long luong, ngay_cong;
    public NhanVien(String ma, String ten, long luong, long ngay_cong){
        this.ma = ma;
        this.ten = ten;
        this.luong = luong;
        this.ngay_cong = ngay_cong;
    }
     public String id() {
        return ma.substring(0, 1);
    }

    public int year() {
        return Integer.parseInt(ma.substring(1, 3));
    }

    public String getMaPhong() {
        return ma.substring(3);
    }

    public long luong() {
        return luong * ngay_cong * 1000;
    }
    @Override
    public String toString(){
        return ma+" "+ten;
    }
}

class Thke{
    private String ma_phong_ban;
    PhongBan b;
    NhanVien n;
    public Thke(String ma_phong_ban,PhongBan b, NhanVien n){
        this.ma_phong_ban = ma_phong_ban;
        this.b = b;
        this.n = n;
    }
    public long money(){
        long ans = n.luong();
        String ma = n.id();
        int y = n.year();
        if(ma.equals("A")){
            if(y <=3) return ans*10;
            else if(y<=8) return ans*12;
            else if(y<=15) return ans*14;
            else return ans * 20;
        }
        else if(ma.equals("B")){
            if(y <=3) return ans*10;
            else if(y<=8) return ans*11;
            else if(y<=15) return ans*13;
            else return ans * 16;
        }
        else if(ma.equals("C")){
            if(y <=3) return ans*9;
            else if(y<=8) return ans*10;
            else if(y<=15) return ans*12;
            else return ans * 14;
        }
        else if(ma.equals("D")){
            if(y <=3) return ans*8;
            else if(y<=8) return ans*9;
            else if(y<=15) return ans*11;
            else return ans * 13;
        }
        return 0;
    }
    @Override
    public String toString(){
        return n+" "+money();
    }
}

public class j5078 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        
        int n = sc.nextInt();
        sc.nextLine();
        
        HashMap<String,PhongBan> mpb = new HashMap<>();
        
        for(int i=0;i<n;i++){
            String[] s = sc.nextLine().trim().split("\\s+",2);
            String ma_phong = s[0];
            String ten_phong = s[1];
            
            PhongBan pb = new PhongBan(ma_phong, ten_phong);
            mpb.put(ma_phong,pb);
        }
        
        int m = sc.nextInt();
        sc.nextLine();
        ArrayList<NhanVien> list = new ArrayList<>();
        
        for(int i=0;i<m;i++){
            String ma = sc.nextLine();
            String ten = sc.nextLine();
            long luong = Long.parseLong(sc.nextLine());
            long ngay_cong = Long.parseLong(sc.nextLine());
            
            list.add(new NhanVien(ma,ten,luong,ngay_cong));
        }
        
        String ma_phong_ban = sc.nextLine();
        PhongBan pb = mpb.get(ma_phong_ban);
        
        System.out.println("Bang luong phong "+pb.getTenPhong()+":");
        
        for (NhanVien nv : list) {
            if (nv.getMaPhong().equals(ma_phong_ban)) {
                Thke tk = new Thke(ma_phong_ban, pb, nv);
                System.out.println(tk);
            }
        }
    }
}
