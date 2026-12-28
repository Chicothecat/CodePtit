package java_chuong_1;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public class j1013 {
    static final long LIMIT = 1_000_000_000L;

    // Kiểm tra n có phải số nguyên tố hay không (n >= 2)
    static boolean isPrime(long n) {
        if (n < 2) return false;
        if (n % 2 == 0) return n == 2;
        if (n % 3 == 0) return n == 3;
        for (long i = 5; i * i <= n; i += 6) {
            if (n % i == 0 || n % (i + 2) == 0) return false;
        }
        return true;
    }

    static long solve(long k, long p, List<Long> primesFromP) {
        if (k == 1) return p <= LIMIT ? p : 0;
        long count = 1; // đã tính số P

        for (int idx = 0; idx < primesFromP.size(); idx++) {
            long a = primesFromP.get(idx);
            if (a == p) {
                // a == P: các số P*(P^X) với X >= 2
                long power = p; // P^1
                for (int x = 2; x <= 60; x++) {
                    if (power > LIMIT / p) break; // P^X vượt giới hạn
                    power *= p; // P^X
                    if (p > LIMIT / power) break; // P * P^X vượt giới hạn
                    long value = p * power;
                    count++;
                    if (count == k) return value;
                }
            } else {
                // a != P và a nguyên tố: số P*a^X với X >= 2
                long power = a;
                for (int x = 2; x <= 60; x++) {
                    if (power > LIMIT / a) break;
                    power *= a; // a^X
                    if (p > LIMIT / power) break;
                    long value = p * power;
                    count++;
                    if (count == k) return value;
                }
            }
        }
        return 0;
    }

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        String line = br.readLine();
        if (line == null) return;

        StringTokenizer st = new StringTokenizer(line);
        if (!st.hasMoreTokens()) return;
        long k = Long.parseLong(st.nextToken());
        long p = Long.parseLong(st.nextToken());

        // P không nguyên tố -> không có số nào có thừa số nguyên tố nhỏ nhất bằng P
        if (!isPrime(p) || p > LIMIT) {
            System.out.println(0);
            return;
        }

        // Liệt kê mọi số nguyên tố a <= LIMIT và a >= P (đều <= 1e9)
        List<Long> candidates = new ArrayList<>();
        for (long a = p; a <= LIMIT; a++) {
            if (isPrime(a)) candidates.add(a);
        }

        System.out.println(solve(k, p, candidates));
    }
}
