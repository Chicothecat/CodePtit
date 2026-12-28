package java_chuong_1.Java_c2;

import java.util.Scanner;

public class j3035 {
    static Scanner sc = new Scanner(System.in);

    static void solve() {
        String s1 = sc.next();
        String s2 = sc.next();
        int n = s1.length();

        int qCount = 0;
        for (int i = 0; i < n; i++) {
            if (s1.charAt(i) == '?') qCount++;
        }

        long ans = 0;

        for (int i = 0; i < n; i++) {
            char c1 = s1.charAt(i);
            char c2 = s2.charAt(i);

            if (c1 == '?') {
                qCount--; 
                
                int bDigit = c2 - '0';
                int greaterChoices = 9 - bDigit;
                
                // ans += (số lựa chọn lớn hơn) * (10 ^ qCount)
                ans += (long) greaterChoices * (long) Math.pow(10, qCount);

                // Điền c1 == c2: tiếp tục vòng lặp để xét các vị trí phía sau
            } else {
                if (c1 > c2) {
                    // TODO: Đã lớn hơn hẳn, cộng toàn bộ khả năng của các dấu '?' phía sau vào ans
                    // TODO: Sau đó break luôn vì không cần xét tiếp nữa
                } else if (c1 < c2) {
                    // TODO: Đã nhỏ hơn hẳn, xử lý lệnh gì ở đây?
                }
                // Nếu c1 == c2 thì không làm gì cả, vòng for tự chạy tiếp sang i + 1
            }
        }

        System.out.println(ans);
    }

    public static void main(String[] args) {
        int t = sc.nextInt();
        while (t-- > 0) {
            solve();
        }
    }
}