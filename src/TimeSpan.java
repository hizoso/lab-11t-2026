import exceptions.timespan.IllegalInputTimeSpanException;
import exceptions.timespan.IllegalScaleFactorException;
import exceptions.timespan.NegativeTimeSpanException;

/**
 * Часовий інтервал у годинах та хвилинах (клас з лабораторної роботи №5).
 * Інтервал не буває від'ємним, хвилини завжди в межах 0..59.
 * Некоректні ситуації обробляються власними класами виключень.
 */
public class TimeSpan {
    private int hours;
    private int minutes;

    public TimeSpan() {
        this(0, 0);
    }

    public TimeSpan(int minutes) {
        checkMinutes(minutes);
        this.hours = minutes / 60;
        this.minutes = minutes % 60;
    }

    public TimeSpan(int hours, int minutes) {
        checkHoursMinutes(hours, minutes);
        this.hours = hours;
        this.minutes = minutes;
    }

    public TimeSpan(TimeSpan span) {
        this(span.getHours(), span.getMinutes());
    }

    public int getHours() {
        return hours;
    }

    public int getMinutes() {
        return minutes;
    }

    public void add(int hours, int minutes) {
        checkHoursMinutes(hours, minutes);
        setTotal(getTotalMinutes() + hours * 60 + minutes);
    }

    public void add(int minutes) {
        checkMinutes(minutes);
        setTotal(getTotalMinutes() + minutes);
    }

    public void add(TimeSpan span) {
        add(span.getHours(), span.getMinutes());
    }

    public void subtract(int hours, int minutes) {
        checkHoursMinutes(hours, minutes);
        subtract(hours * 60 + minutes);
    }

    // Якщо віднімається більше, ніж є в інтервалі, викидається
    // NegativeTimeSpanException, а сам об'єкт залишається без змін
    public void subtract(int minutes) {
        checkMinutes(minutes);
        int result = getTotalMinutes() - minutes;
        if (result < 0) {
            throw new NegativeTimeSpanException(
                    "Інтервал " + this + " не можна зменшити на " + minutes + " хв: результат від'ємний");
        }
        setTotal(result);
    }

    public void subtract(TimeSpan span) {
        subtract(span.getHours(), span.getMinutes());
    }

    public double getTotalHours() {
        return hours + minutes / 60.0;
    }

    public int getTotalMinutes() {
        return hours * 60 + minutes;
    }

    public void scale(int factor) {
        if (factor <= 0) {
            throw new IllegalScaleFactorException("Множник повинен бути більшим за 0, отримано: " + factor);
        }
        setTotal(getTotalMinutes() * factor);
    }

    // Записує загальну кількість хвилин з перерахунком у години
    private void setTotal(int totalMinutes) {
        if (totalMinutes < 0) {
            throw new NegativeTimeSpanException("Інтервал не може бути від'ємним: " + totalMinutes + " хв");
        }
        hours = totalMinutes / 60;
        minutes = totalMinutes % 60;
    }

    private static void checkMinutes(int minutes) {
        if (minutes < 0) {
            throw new IllegalInputTimeSpanException("Кількість хвилин не може бути від'ємною: " + minutes);
        }
    }

    private static void checkHoursMinutes(int hours, int minutes) {
        if (hours < 0) {
            throw new IllegalInputTimeSpanException("Кількість годин не може бути від'ємною: " + hours);
        }
        if (minutes < 0 || minutes > 59) {
            throw new IllegalInputTimeSpanException("Хвилини повинні бути в межах від 0 до 59, отримано: " + minutes);
        }
    }

    @Override
    public String toString() {
        return hours + " год " + minutes + " хв";
    }
}
