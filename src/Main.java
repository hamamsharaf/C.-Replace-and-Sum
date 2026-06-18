//
//import java.util.Scanner;
//
//public class Main {
//    public static void main(String[] args) {
//        Scanner in = new Scanner(System.in);
//        int t = in.nextInt();
//        while (t-- > 0) {
//            int n = in.nextInt();
//            int q = in.nextInt();
//            int[] a = new int[n];
//            for (int i = 0; i < n; i++) {
//                a[i] = in.nextInt();
//            }
//            int[] b = new int[n];
//            for (int i = 0; i < n; i++) {
//                b[i] = in.nextInt();
//            }
//            int[][] lr = new int[q][2];
//            for (int i = 0; i < q; i++) {
//                for (int j = 0; j < 2; j++) {
//                    lr[i][j] = in.nextInt();
//                }
//            }
//            for (int i = 0; i < n; i++) {
//                int val = a[i];
//                int val2 = b[i];
//                a[i] = Math.max(val, val2);
//            }
//            for (int i = 0; i < n - 1; i++) {
//                if (a[i] < a[i + 1]) {
//                    a[i] = a[i + 1];
//                }
//            }
//                int sum = 0;
//                int k = 0;
//
//                for (int i = 0; i < q; i++) {
//                    int m = 0;
//                    int l = lr[k][m];
//                    int r = lr[k][m + 1];
//                    for (int j = l - 1; j < r; j++) {
//                        sum += a[j];
//                    }
//                    System.out.print(sum + " ");
//                    sum = 0;
//                    k++;
//
//                }
//            }
//
//        }
//    }
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int n = sc.nextInt();
            int q = sc.nextInt();

            long[] a = new long[n + 5];
            long[] b = new long[n + 5];
            long[] pref = new long[n + 5];

            for (int i = 1; i <= n; i++) {
                a[i] = sc.nextLong();
            }
            for (int i = 1; i <= n; i++) {
                b[i] = sc.nextLong();
            }

            a[n + 1] = 0;

            for (int i = n; i > 0; i--) {
                a[i] = Math.max(Math.max(a[i], a[i + 1]), b[i]);
            }

            pref[0] = 0;
            for (int i = 1; i <= n; i++) {
                pref[i] = pref[i - 1] + a[i];
            }

            for (int i = 1; i <= q; i++) {
                int L = sc.nextInt();
                int R = sc.nextInt();
                System.out.print((pref[R] - pref[L - 1]) + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}
