import java.util.*;

class SP {
    private String ma,ten;
    private long loai1,loai2;
    public SP(String ma,String ten,long loai1,long loai2){
        this.ma = ma;
        this.ten = ten;
        this.loai1 = loai1;
        this.loai2 = loai2;
    }
    public String getname(){
        return ten;
    }
    public long price1(){
        return loai1;
    }
    public long price2(){
        return loai2;
    }
    @Override
    public String toString(){
        return ten;
    }
}
class HD{
    private String ma_HD;
    private long sluong;
    private SP a;
    public HD(String ma_HD, long sluong,SP a){
        this.ma_HD = ma_HD;
        this.sluong = sluong;
        this.a = a;
    }
    public long sale(){
        char id = ma_HD.charAt(2);
        if(id=='1'){
            if(sluong >= 150){
                return a.price1()*sluong*50/100;
            }
            else if(sluong >= 100){
                return a.price1()*sluong*30/100;
            }
            else if(sluong >=50) return a.price1()*sluong*15/100;
            else return 0;
        }
        else{
            if(sluong >= 150){
                return a.price2()*sluong*50/100;
            }
            else if(sluong >= 100){
                return a.price2()*sluong*30/100;
            }
            else if(sluong >=50) return a.price2()*sluong*15/100;
            else return 0;
        }
    }
    
    public long money(){
        char id = ma_HD.charAt(2);
        if(id=='1'){
            return a.price1()*sluong - sale();
        }
        else{
            return a.price2()*sluong - sale();
        }
    }
    @Override 
    public String toString(){
        return ma_HD +" "+a.getname()+" "+sale()+" "+money();
    }
}
public class j6001 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();
        
        HashMap<String,SP> map = new HashMap<>();
        for(int i=0;i<n;i++){
            String ma = sc.nextLine();
            String ten = sc.nextLine();
            long loai1 = sc.nextLong();
            long loai2 = sc.nextLong();
            sc.nextLine();
            SP s = new SP(ma,ten,loai1,loai2);
            map.put(ma,s);
        }
        int m = sc.nextInt();
        sc.nextLine();
        
        ArrayList<HD> list = new ArrayList<>();
        for (int i = 0; i < m; i++) {
            String ma_HD = sc.next();
            long sluong = sc.nextLong();

            SP a = map.get(ma_HD.substring(0, 2));

            ma_HD += "-" + String.format("%03d", i + 1);

            list.add(new HD(ma_HD, sluong, a));
        }
        Collections.sort(list, new Comparator<HD>(){
           @Override
           public int compare(HD a, HD b){
               return Long.compare(b.money(), a.money());
           }
        });
        for (HD x : list) {
            System.out.println(x);
        }
    }
}
