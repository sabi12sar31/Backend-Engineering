import java.util.*;

class Maxprofit {

    public static void maxProfit(int n) {

        int[] dp = new int[n + 1];
        int[] t = new int[n + 1];
        int[] p = new int[n + 1];
        int[] c = new int[n + 1];

        for (int i = 1; i <= n; i++) {

            int maxProfit = 0;
            int tCount = 0, pCount = 0, cCount = 0;

            // Theatre
            if (i >= 5) {
                int profit = dp[i - 5] + (i - 5) * 1500;
                if (profit > maxProfit) {
                    maxProfit = profit;
                    tCount = t[i - 5] + 1;
                    pCount = p[i - 5];
                    cCount = c[i - 5];
                }
            }

            // Pub
            if (i >= 4) {
                int profit = dp[i - 4] + (i - 4) * 1000;
                if (profit > maxProfit) {
                    maxProfit = profit;
                    tCount = t[i - 4];
                    pCount = p[i - 4] + 1;
                    cCount = c[i - 4];
                }
            }

            // Commercial
            if (i >= 10) {
                int profit = dp[i - 10] + (i - 10) * 2000;
                if (profit > maxProfit) {
                    maxProfit = profit;
                    tCount = t[i - 10];
                    pCount = p[i - 10];
                    cCount = c[i - 10] + 1;
                }
            }

            dp[i] = maxProfit;
            t[i] = tCount;
            p[i] = pCount;
            c[i] = cCount;
        }

        System.out.println("T:" + t[n] + " P:" + p[n] + " C:" + c[n]);
        System.out.println("Earnings: " + dp[n]);
    }

    public static void main(String[] args) {
        maxProfit(7);
        maxProfit(8);
        maxProfit(13);
    }
