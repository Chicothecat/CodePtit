import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.*;

class ks implements Comparable <ks> {
    String ma,ten,phong,start,end;
    long tien;
    
    public ks(Scanner sc,int i){
        ma = String.format("KH%02d",i);
        ten = sc.nextLine();
        phong = sc.nextLine();
        start = sc.nextLine();
        end = sc.nextLine();
        tien = Long.parseLong(sc.nextLine());
    }
    public long tg(){
        DateTimeFormatter t = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate s = LocalDate.parse(start,t);
        LocalDate e = LocalDate.parse(end,t);
        
        return ChronoUnit.DAYS.between(s, e)+1;
    }
    public long price(){
        int id = Integer.parseInt(phong.substring(0,1));
        int[] tang ={25,34,50,80};
        return  tang[id-1]*tg()+tien;
    }
    @Override 
    public int compareTo(ks other){
        return Long.compare(other.price(),this.price());
    }
    @Override 
    public String toString(){
        return String.format("%s %s %s %d %d",ma,ten,phong,tg(),price());
    }
}

public class j05016 {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt(); sc.nextLine();
        ArrayList<ks> list = new ArrayList<>();
        for(int i=0;i<n;i++){
            list.add(new ks(sc,i+1));
        }
        Collections.sort(list);
        for(ks x : list) System.out.println(x);
    }
}
