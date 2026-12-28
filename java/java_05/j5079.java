import java.util.*;

class lophoc {
    private String ma, ten, nhom, gv;

    public lophoc(String ma, String ten, String nhom, String gv) {
        this.ma = ma;
        this.ten = ten;
        this.nhom = nhom;
        this.gv = gv;
    }

    public String get_ma() {
        return ma;
    }

    public String get_ten() {
        return ten;
    }

    public String get_nhom() {
        return nhom;
    }

    @Override
    public String toString() {
        return nhom + " " + gv;
    }
}

class danhsach {
    private String key_mon;

    public danhsach(String key_mon) {
        this.key_mon = key_mon;
    }

    public void in(HashMap<String, lophoc> map) {
        ArrayList<lophoc> ds = new ArrayList<>();

        for (lophoc x : map.values()) {
            if (x.get_ma().equals(key_mon)) {
                ds.add(x);
            }
        }

        ds.sort(new Comparator<lophoc>() {
            @Override
            public int compare(lophoc a, lophoc b) {
                return Integer.compare(
                    Integer.parseInt(a.get_nhom()),
                    Integer.parseInt(b.get_nhom())
                );
            }
        });

        if (!ds.isEmpty()) {
            System.out.println(
                "Danh sach nhom lop mon " + ds.get(0).get_ten() + ":"
            );

            for (lophoc lop : ds) {
                System.out.println(lop);
            }
        }
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = Integer.parseInt(sc.nextLine().trim());

        HashMap<String, lophoc> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            String ma = sc.nextLine().trim();
            String ten = sc.nextLine().trim();
            String nhom = sc.nextLine().trim();
            String gv = sc.nextLine().trim();

            lophoc cl = new lophoc(ma, ten, nhom, gv);
            map.put(ma + "_" + nhom, cl);
        }

        int m = Integer.parseInt(sc.nextLine().trim());
        ArrayList<danhsach> list = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            String key_mon = sc.nextLine().trim();
            list.add(new danhsach(key_mon));
        }

        for (danhsach ds : list) {
            ds.in(map);
        }
    }
}