import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.function.IntFunction;

/** Problem 1: Rate limiter replay. */
public class RateLimiter {

    /** One request: its time in whole seconds and the client that sent it. */
    public record Request(int time, String client) {}

    /**
     * Replays requests in list order and reports which ones are rejected.
     *
     * <p>A request at time t is accepted if its client has fewer than {@code limit} accepted
     * requests with times in [t - window + 1, t]. Otherwise it is rejected. Rejected requests
     * never count towards the limit.
     *
     * <p>Write a static method below that the tests call as:
     * {@code List<Integer> rejected = rejectedIndices(requests, window, limit);}
     *
     * <ul>
     *   <li>requests: sorted by time; 0 to 200,000 items; time is 0 to 1,000,000,000
     *   <li>window: 1 to 1,000,000,000 seconds
     *   <li>limit: 1 to 1,000,000,000
     *   <li>returns: indices of the rejected requests, in increasing order
     * </ul>
     */
    // Write your method here.

    public static List<Integer> rejectedIndices(List<Request> requests, int window, int limit){
        List<Integer> res = new ArrayList<>();

        Map<String, Queue<Integer>> map = new HashMap<>();
        for (int i = 0; i < requests.size(); i++){
            Request req = requests.get(i);
            if (map.containsKey(req.client)){
                Queue<Integer> queue = map.get(req.client);
                while (queue.peek() != null && (req.time - window + 1) > queue.peek()){
                    queue.remove();
                }
                if (queue.size() < limit){
                    map.get(req.client).offer(req.time);
                }
                else{
                    res.add(i);
                }
            }else{
                map.put(req.client, new ArrayDeque<>(List.of(req.time)));
            }
        }

        return res;
    }

    public static void main(String[] args) {
        runAll();
    }

    // ----- Test code below. Stop reading here: hidden cases. -----

    private static int passed;
    private static int total;

    private static void runAll() {
        check("example 1", 10, 2, at("1a 2a 3a 11a 12a"), List.of(2));
        check("example 2", 5, 1, at("1a 1b 1a 5a 6a"), List.of(2, 3));
        check("hidden 1", 10, 1, at(""), List.of());
        check("hidden 2", 1, 1, at("0a 0a 1a"), List.of(1));
        check("hidden 3", 3, 2, at("4a 4a 4a 4a"), List.of(2, 3));
        check("hidden 4", 3, 1, at("1a 2a 3a 4a"), List.of(1, 2));
        check("hidden 5", 2, 3, at("1a 1a 1a 10a 10a 10a 10a"), List.of(6));
        check("hidden 6", 1_000_000_000, 1_000_000_000, at("0a 1000000000a"), List.of());
        check("hidden 7", 10, 1, at("1a 2b 3a 4b 11a 12b"), List.of(2, 3));
        check("hidden 8 (large)", 1_000_000_000, 1_000_000_000,
                build(200_000, i -> new Request(i, "a")), List.of());
        System.out.println(passed + "/" + total + " passed");
    }

    private static void check(String name, int window, int limit,
            List<Request> requests, List<Integer> expected) {
        total++;
        long start = System.nanoTime();
        String result;
        try {
            List<Integer> actual = rejectedIndices(requests, window, limit);
            long millis = (System.nanoTime() - start) / 1_000_000;
            if (!expected.equals(actual)) {
                result = "FAIL" + (name.startsWith("example")
                        ? " expected " + expected + " got " + actual : "");
            } else if (millis > 2000) {
                result = "TOO SLOW (" + millis + " ms)";
            } else {
                passed++;
                result = "pass";
            }
        } catch (RuntimeException e) {
            result = "ERROR " + e.getClass().getSimpleName();
        }
        System.out.println(name + ": " + result);
    }

    private static List<Request> at(String spec) {
        List<Request> requests = new ArrayList<>();
        for (String token : spec.split(" ")) {
            if (!token.isEmpty()) {
                int last = token.length() - 1;
                requests.add(new Request(
                        Integer.parseInt(token.substring(0, last)), token.substring(last)));
            }
        }
        return requests;
    }

    private static List<Request> build(
            int size, IntFunction<Request> factory) {
        List<Request> requests = new ArrayList<>(size);
        for (int i = 0; i < size; i++) {
            requests.add(factory.apply(i));
        }
        return requests;
    }
}