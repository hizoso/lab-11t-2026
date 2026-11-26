package exceptions.timespan;

/**
 * Викидається, коли вхідний інтервал некоректний: від'ємні години чи хвилини
 * або хвилин більше 59 (при заданні годин і хвилин окремо).
 */
public class IllegalInputTimeSpanException extends TimeSpanException {
    public IllegalInputTimeSpanException(String message) {
        super(message);
    }
}
