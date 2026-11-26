package exceptions.timespan;

/**
 * Викидається, коли значення поточного TimeSpan стало б від'ємним.
 */
public class NegativeTimeSpanException extends TimeSpanException {
    public NegativeTimeSpanException(String message) {
        super(message);
    }
}
