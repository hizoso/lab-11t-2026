package exceptions.timespan;

/**
 * Викидається, коли множник у методі scale() некоректний (нуль або від'ємний).
 */
public class IllegalScaleFactorException extends TimeSpanException {
    public IllegalScaleFactorException(String message) {
        super(message);
    }
}
