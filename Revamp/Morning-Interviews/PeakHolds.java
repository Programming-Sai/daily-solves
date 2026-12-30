import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Peak held funds.
 *
 * <p>A payments platform places temporary holds on a merchant's balance. Each hold is
 * (start, end, amount), with times in whole minutes. A hold is active from start (inclusive)
 * to end (exclusive). Write {@code peakHold(holds)}, which returns the largest total amount held
 * at any moment, and the earliest minute that total is reached.
 *
 * <p>The holds are not sorted. Amounts are positive integers, end is greater than start, and
 * minutes are never negative. With no holds, return {@code NO_HOLDS}.
 *
 * <pre>
 * Example A: [(1, 5, 30), (2, 4, 50), (6, 8, 70)]      returns (80, 2)
 * Example B: [(0, 10, 40), (10, 20, 40), (12, 15, 10)] returns (50, 12)
 * Example C: [(6, 10, 70), (1, 5, 30), (4, 8, 50)]     returns (120, 6)
 * </pre>
 *
 * <p>Run with: java PeakHold.java
 */
public class PeakHolds {

    /** Funds reserved from start (inclusive) to end (exclusive); amount is positive. */
    record Hold(int start, int end, int amount) {}

    /** Largest total held and the earliest minute it is reached. */
    record Peak(long total, int minute) {}

    /* Events element */
    record Event(int time, int amt){}

    /** The answer when there are no holds. */
    static final Peak NO_HOLDS = new Peak(0, -1);

    static Peak peakHold(List<Hold> holds) {
        // Init vars
        long runningSum = 0;
        long maxSum = 0;
        int earliest = -1;
        List<Event> events = new ArrayList<>();

        // Build events
        for (Hold hold : holds){
            events.add(new Event(hold.start, hold.amount));
            events.add(new Event(hold.end, -hold.amount));
        }

        // Sort events array
        events.sort(Comparator.comparingInt(Event::time).thenComparingInt(Event::amt));

        // Traverse for max and earliest
        for (Event event: events){
            runningSum += event.amt;
            if (event.amt > 0 && runningSum > maxSum){
                maxSum = runningSum;
                earliest = event.time;
            }
        }

        // Return Peak
        return new Peak(maxSum, earliest);
    }

    // ----- Tests below: no need to read past this line. -----

    public static void main(String[] args) {
        check("example A", new Peak(80, 2), hold(1, 5, 30), hold(2, 4, 50), hold(6, 8, 70));
        check("example B", new Peak(50, 12), hold(0, 10, 40), hold(10, 20, 40), hold(12, 15, 10));
        check("example C", new Peak(120, 6), hold(6, 10, 70), hold(1, 5, 30), hold(4, 8, 50));
        check("no holds", NO_HOLDS);
        check("single hold", new Peak(25, 3), hold(3, 4, 25));
        check("back to back", new Peak(10, 0), hold(5, 10, 10), hold(0, 5, 10));
        check("tied peaks", new Peak(50, 1), hold(8, 9, 50), hold(1, 2, 50));
        check("identical", new Peak(60, 2), hold(2, 6, 20), hold(2, 6, 20), hold(2, 6, 20));
        check("nested", new Peak(35, 8), hold(1, 20, 5), hold(3, 5, 10), hold(8, 10, 30));
        check("chained", new Peak(30, 9),
                hold(1, 10, 10), hold(2, 3, 10), hold(5, 12, 10), hold(9, 11, 10));
        check("large amounts", new Peak(4_000_000_000L, 1),
                hold(0, 3, 2_000_000_000), hold(1, 2, 2_000_000_000));
    }

    private static Hold hold(int start, int end, int amount) {
        return new Hold(start, end, amount);
    }

    private static void check(String name, Peak expected, Hold... holds) {
        Peak actual = peakHold(List.of(holds));
        String verdict = expected.equals(actual) ? "PASS" : "FAIL";
        System.out.println(verdict + " " + name + ": expected " + expected + ", got " + actual);
    }
}