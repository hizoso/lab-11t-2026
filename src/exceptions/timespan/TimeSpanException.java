package exceptions.timespan;

/**
 * Базовий клас для всіх виключних ситуацій, пов'язаних з інтервалом часу.
 */
public class TimeSpanException extends RuntimeException {
    public TimeSpanException(String message) {
        super(message);
    }
}
