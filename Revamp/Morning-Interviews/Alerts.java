import java.util.Arrays;


/*
 * Alert overlap
 *
 * You get n alerts. Each alert is a pair [start, end) and is active
 * from start (inclusive) to end (exclusive). Given an integer k,
 * return the length of the longest continuous stretch of time where
 * at least k alerts are active at once. Return 0 if there is none.
 *
 * The input is unsorted. "Length" means length of time, not a count
 * of alerts.
 *
 * Constraints:
 *   1 <= k <= n <= 10^5
 *   0 <= start < end <= 10^9
 *
 * Signature:
 *   public static int longestStretch(int[][] alerts, int k)
 *
 * Example 1
 *   alerts = [[1,6],[2,8],[5,10],[12,15]], k = 2
 *   output = 6
 *   At least 2 alerts are active from time 2 to time 8, so 8 - 2 = 6.
 *
 * Example 2
 *   alerts = [[0,4],[4,7],[9,11]], k = 1
 *   output = 7
 *   The first alert ends at 4 as the second starts, so there is no gap.
 *   Something is active from 0 to 7. The gap from 7 to 9 breaks it,
 *   and [9,11) is only 2 long.
 */
public class Alerts {
    static int passed = 0, total = 0;

    static void check(String name, int[][] alerts, int k, int expected) {
        total++;
        int got = longestStretch(alerts, k);
        if (got == expected) {
            passed++;
            System.out.println("PASS " + name);
        } else {
            System.out.println("FAIL " + name + " expected " + expected + " got " + got);
        }
    }

    public static void main(String[] args) {
        check("example 1", new int[][]{{1,6},{2,8},{5,10},{12,15}}, 2, 6);
        check("example 2, touching alerts", new int[][]{{0,4},{4,7},{9,11}}, 1, 7);
        check("single alert, k=1", new int[][]{{3,9}}, 1, 6);
        check("k too high", new int[][]{{1,5},{2,6}}, 3, 0);
        check("no overlap, k=2", new int[][]{{1,2},{3,4},{5,6}}, 2, 0);
        check("gap between stretches", new int[][]{{0,3},{5,10}}, 1, 5);
        check("tie at 4, k=1", new int[][]{{0,4},{4,8}}, 1, 8);
        check("tie at 4, k=2", new int[][]{{0,4},{0,4},{4,8},{4,8}}, 2, 8);
        check("identical alerts", new int[][]{{2,7},{2,7},{2,7}}, 3, 5);
        check("count above k", new int[][]{{0,10},{1,9},{2,8},{3,7}}, 2, 8);
        check("two stretches", new int[][]{{0,2},{0,2},{5,12},{5,12}}, 2, 7);
        check("unsorted input", new int[][]{{12,15},{5,10},{1,6},{2,8}}, 2, 6);
        check("large times", new int[][]{{0,1000000000},{1,1000000000}}, 2, 999999999);
        System.out.println(passed + " / " + total + " passed");
    }

    public static int longestStretch(int[][] alerts, int k){
        int[][] opened = new int[2*alerts.length][2];

        for (int i = 0; i < alerts.length; i++){
            int start = alerts[i][0];
            int end = alerts[i][1];
            opened[2*i][0] = start;
            opened[2*i][1] = 1;

            opened[2*i+1][0] = end;
            opened[2*i+1][1] = -1;
        }

        Arrays.sort(opened, (a, b) -> {
            if (a[0] != b[0]) return Integer.compare(a[0], b[0]);
            return Integer.compare(b[1], a[1]);
        });

        int currentActive = 0;
        int maxK = 0;
        int climb = 0;

        for (int[] e : opened){
            currentActive += e[1];
            if (currentActive == k && e[1] == 1){
                climb = e[0];
            }
            if (currentActive == k-1 && e[1] == -1){
                maxK = Math.max(maxK, e[0] - climb);
            }
        }


        return maxK;
    }
}