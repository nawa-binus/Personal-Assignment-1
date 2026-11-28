package mahasiswa;

import java.util.function.Supplier;

/**
 * SafeCall
 */
public class SafeCall<T> {
    public static <T> T call(Supplier<T> fn) {
        long waitTimeMs = 1000;
        T result;

        while (true) {
            try {
                result = fn.get();
                break;
            } catch(RuntimeException e) {
                System.out.println("Input tidak valid mohon dicoba lagi.");
                try {
                    Thread.sleep(waitTimeMs);
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                    throw new RuntimeException("Retry interrupted", ie);
                }
            }
        }

        return result;
    }
}
