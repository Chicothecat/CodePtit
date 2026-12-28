import java.util.*;

class hs implements Comparable<hs> {
    String ten, ma;
    double diemTB;

    public hs(Scanner sc, int i) {
        ma = String.format("HS%02d", i);
        ten = sc.nextLine();

        double tong = 0;
        for (int j = 0; j < 10; j++) {
            double diem = sc.nextDouble();
            tong += diem * (j < 2 ? 2 : 1);
        }
        sc.nextLine();

        diemTB = Math.round(tong / 12 * 10) / 10.0;
    }

    public String hk() {
        if (diemTB >= 9) return "XUAT SAC";
        if (diemTB >= 8) return "GIOI";
        if (diemTB >= 7) return "KHA";
        if (diemTB >= 5) return "TB";
        return "YEU";
    }

    @Override
    public int compareTo(hs other) {
        int cmp = Double.compare(other.diemTB, this.diemTB);
        if (cmp != 0) return cmp;
        return this.ma.compareTo(other.ma);
    }

    @Override
    public String toString() {
        return ma + " " + ten + " "
                + String.format(Locale.US, "%.1f", diemTB)
                + " " + hk();
    }
}

public class j05018 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);

        int n = Integer.parseInt(sc.nextLine().trim());
        ArrayList<hs> list = new ArrayList<>();

        for (int i = 1; i <= n; i++) {
            list.add(new hs(sc, i));
        }

        Collections.sort(list);

        for (hs x : list) {
            System.out.println(x);
        }
    }
}