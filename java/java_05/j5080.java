import java.util.*;

class lop{
    private String ma,ten,nhom,gv;
    public lop(String ma,String ten, String nhom, String gv){
        this.ma = ma;
        this.ten = ten;
        this.nhom = nhom;
        this.gv = gv;
    }
    
    public int get_nhom(){
        return Integer.parseInt(nhom);
    }
    public String get_ma(){
        return ma;
    }
    public String get_gv(){
        return gv;
    }
    
    @Override 
    public String toString(){
        return ma+" "+ten+" "+nhom;
    }
}

class dsach{
    private String gvien;
    public dsach(String gvien){
        this.gvien = gvien;
    }
    public void in(HashMap<String,lop> map){
        ArrayList<lop> list = new ArrayList<>();
        for(lop x : map.values()){
            if(x.get_gv().equals(gvien)){
                list.add(x);
            }
        }
        list.sort(new Comparator<lop>(){
            @Override
            public int compare(lop a,lop b){
                if(!a.get_ma().equals(b.get_ma())){
                    return a.get_ma().compareTo(b.get_ma());
                }
                return Integer.compare(
                a.get_nhom(),
                b.get_nhom()
                );
            }
        });
        if(!list.isEmpty()){
            System.out.println("Danh sach cho giang vien" + " "+gvien+":");
            for(lop x : list){
                System.out.println(x);
            }
        }
    }
}

public class j5080 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        
        HashMap<String,lop> map = new HashMap<>();
        
        for(int i=0;i<n;i++){
            String ma = sc.nextLine();
            String ten = sc.nextLine();
            String nhom = sc.nextLine();
            String gv = sc.nextLine();
            lop a  = new lop(ma,ten,nhom,gv);
            map.put(ma+"_"+nhom,a);
        }
        int m = sc.nextInt();
        sc.nextLine();
        ArrayList<dsach> list = new ArrayList<>();
        for(int i=0;i<m;i++){
            String gvien = sc.nextLine();
            list.add(new dsach(gvien));
        }
        for(dsach ds : list){
            ds.in(map);
        }
    }
}
