import java.util.HashMap;
import java.util.Map;

public class PayoutService {

    public interface Gateway {
        // Throws GatewayTimeoutException if no reply arrives in time.
        // Throws InvalidAccountException if the account is rejected.
        String send(String reference, String account, long amountPesewas);
    }

    public static class GatewayTimeoutException extends RuntimeException {}

    public static class InvalidAccountException extends RuntimeException {}

    public enum Status { PAID, PENDING, FAILED }

    public record Result(String reference, Status status, String gatewayId) {}

    private final Gateway gateway;
    private final int maxRetries;
    private final long firstDelay;
    private final Map<String, Result> results = new HashMap<>();

    public PayoutService(Gateway gateway, int maxRetries, long firstDelay) {
        this.gateway = gateway;
        this.maxRetries = maxRetries;
        this.firstDelay = firstDelay;
    }

    public Result pay(String reference, String account, long amountPesewas) {
        if (amountPesewas <= 0) {
            throw new IllegalArgumentException("amount must be positive");
        }
        if (results.containsKey(reference) && results.get(reference).status != Status.PENDING) {
            return results.get(reference);
        }
        Result result;
        try {
            String id = gateway.send(reference, account, amountPesewas);
            result = new Result(reference, Status.PAID, id);
            results.put(reference, result);
            return result;
        } catch (InvalidAccountException e) {
            result = new Result(reference, Status.FAILED, null);
            results.put(reference, result);
            return result;
        } catch (GatewayTimeoutException e) {

            for (int i = 0; i < this.maxRetries; i++){
                try {
                    long delay = this.firstDelay * (long)Math.pow(2, i);
                    Thread.sleep(delay);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                    result = new Result(reference, Status.PENDING, null);
                    results.put(reference, result);
                    return result;
                }
                try {
                    String id = gateway.send(reference, account, amountPesewas);
                    result = new Result(reference, Status.PAID, id);
                    results.put(reference, result);
                    return result;
                } catch (InvalidAccountException iae) {
                    result = new Result(reference, Status.FAILED, null);
                    results.put(reference, result);
                    return result;
                }  catch (GatewayTimeoutException re) {
                    continue;
                }
            }
        }
        result = new Result(reference, Status.PENDING, null);
        results.put(reference, result);
        return result;
    }
}