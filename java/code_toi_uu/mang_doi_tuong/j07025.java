
package mang_doi_tuong;

/*
Cre: Chicothecat 
 */
import java.io.*;
import java.util.*;
class ts implements Comparable<ts> {
    String ma,ten,t;
    double gpa1,gpa2,gpa3; // gpa1 * 2
    // chi tieu giam dan theo diem xet tuyen 
    // diem chuan >=  trung tuyen 
    double gpa;
    public ts(Scanner sc){
        ma = sc.nextLine().trim();
        ten = sc.nextLine().trim();
        gpa1 = Double.parseDouble(sc.nextLine().trim());
        gpa2 = Double.parseDouble(sc.nextLine().trim());
        gpa3 = Double.parseDouble(sc.nextLine().trim());
        gpa = gpa1*2 + gpa2 + gpa3;
    }
    public double ut(){
        char c = ma.charAt(2);
        if(c=='1') return 0.5;
        else if(c=='2') return 1.0;
        else return 2.5;
    }
    public double xt(){
        return gpa + ut();
    }
    public void tt(double chuan){
        if(xt() + 1e-9 >= chuan) t ="TRUNG TUYEN"; // chong loi lam tron so thuc 
        else t = "TRUOT";
    }
    public String name(){
        String[] word = ten.toLowerCase().trim().split("\\s+");
        String res="";
        for(int i=0;i<word.length;i++){
            res += word[i].substring(0,1).toUpperCase() + word[i].substring(1);
            if(i<word.length-1) res+=" ";
        }
        return res;
    }
    
    public String chuan_hoa(double x){
        if (x == (long) x) return String.format("%d",(long) x);
        else return String.format("%.1f",x);
    }
    
    @Override 
    public int compareTo(ts o){
        int cmp = Double.compare(o.xt(), this.xt());
        if(cmp!=0) return cmp;
        return this.ma.compareTo(o.ma);
    }
    @Override 
    public String toString(){
        return String.format("%s %s %s %s %s",ma,name(),chuan_hoa(ut()),chuan_hoa(xt()),t);
    }
}

public class j07025 {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(new File("THISINH.in"));
        int n = sc.nextInt(); sc.nextLine();
        ArrayList<ts> list = new ArrayList<>();
        for(int i=0;i<n;i++) list.add(new ts(sc));
        Collections.sort(list);
        int k = sc.nextInt();
        int idx = Math.min(k,list.size())-1;
        double chuan = list.get(idx).xt();
        for(ts x : list) x.tt(chuan);
        System.out.printf("%.1f\n", chuan);
        for(ts x : list) System.out.println(x);
    } 
}
