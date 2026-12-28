import java.util.*;

class xet implements Comparable<xet>{
    String ma,ten;
    float t,l,h;
    public xet(Scanner sc){
        ma = sc.nextLine();
        ten = sc.nextLine();
        t = Float.parseFloat(sc.nextLine());
        l = Float.parseFloat(sc.nextLine());
        h = Float.parseFloat(sc.nextLine());
    }
    public float diem_cong(){
        
        String s = ma.substring(0,3);
        if(s.equals("KV1")) return 0.5f;
        else if(s.equals("KV2")) return 1f;
        else return 2.5f;
    }
    public float chuan(){
        return t*2 + l + h;
    }
    public float tong(){
        return chuan()+diem_cong();
    }
    public String trang_thai(){
        if(tong() >= 24) return "TRUNG TUYEN";
        else return "TRUOT ";
    }
    @Override 
    public int compareTo(xet other){
        return Float.compare(other.tong(),this.tong());  
    }
    @Override
    public String toString(){
        String cong = diem_cong() == (int) diem_cong() ? String.valueOf((int) diem_cong()) : String.valueOf(diem_cong());
        String diem =  tong() == (int) tong() ? String.valueOf((int) tong()) :  String.valueOf(tong());
        return ma+" "+ten+" "+cong+" "+diem+" "+trang_thai();
    }
}

public class j05058 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); sc.nextLine();
        ArrayList<xet> list = new ArrayList<>();
        for(int i=0;i<n;i++) list.add(new xet(sc));
        Collections.sort(list);
        for(xet x : list) System.out.println(x);
    }
}
