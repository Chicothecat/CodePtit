import java.util.*;

class Svvien{
    private String ma,ten,gender,dob,dc;

    public Svvien(String ma, String ten, String gender, String dob, String dc){
        this.ma = ma;
        this.ten = ten;
        this.gender = gender;
        this.dob = dob;
        this.dc = dc;
    }

    public String chuan_hoa_ten(){
        String[] word = ten.trim().toLowerCase().split("\\s+");
        String res = "";
        for(String x : word){
            res += Character.toUpperCase(x.charAt(0)) + x.substring(1) + " ";
        }
        return res.trim();
    }

    public String chuan_hoa_ngay(){
        String[] a = dob.split("/");
        return String.format("%02d/%02d/%04d",
                Integer.parseInt(a[0]),
                Integer.parseInt(a[1]),
                Integer.parseInt(a[2]));
    }

    public String getNgay(){
        String[] a = chuan_hoa_ngay().split("/");
        return a[2] + a[1] + a[0];
    }

    @Override
    public String toString(){
        return ma+" "+chuan_hoa_ten()+" "+gender+" "+dc+" "+chuan_hoa_ngay();
    }
}

public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();

        ArrayList<Svvien> list = new ArrayList<Svvien>();

        for(int i = 0; i < n; i++){
            String ma = String.format("KH%03d", i + 1);
            String ten = sc.nextLine();
            String gender = sc.nextLine();
            String dob = sc.nextLine();
            String dc = sc.nextLine();
            list.add(new Svvien(ma,ten,gender,dob,dc));
        }

        Collections.sort(list, new Comparator<Svvien>(){
            @Override
            public int compare(Svvien a, Svvien b){
                return a.getNgay().compareTo(b.getNgay());
            }
        });

        for(Svvien x : list){
            System.out.println(x);
        }
    }
}