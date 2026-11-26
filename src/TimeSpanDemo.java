import exceptions.timespan.IllegalInputTimeSpanException;
import exceptions.timespan.IllegalScaleFactorException;
import exceptions.timespan.NegativeTimeSpanException;
import exceptions.timespan.TimeSpanException;

/**
 * Завдання 1: демонстрація роботи класу TimeSpan та власних виключень.
 */
public class TimeSpanDemo {
    public static void main(String[] args) {
        TimeSpan lecture = new TimeSpan(1, 20);
        System.out.println("Пара: " + lecture);

        lecture.add(0, 45);
        System.out.println("Після додавання 45 хв: " + lecture);

        lecture.scale(2);
        System.out.println("Після множення на 2: " + lecture);

        lecture.subtract(1, 30);
        System.out.println("Після віднімання 1 год 30 хв: " + lecture);

        // 1. Некоректний вхідний інтервал
        try {
            new TimeSpan(2, 75);
        } catch (IllegalInputTimeSpanException e) {
            System.err.println("IllegalInputTimeSpanException: " + e.getMessage());
        }

        try {
            lecture.add(-10);
        } catch (IllegalInputTimeSpanException e) {
            System.err.println("IllegalInputTimeSpanException: " + e.getMessage());
        }

        // 2. Інтервал став би від'ємним - об'єкт не змінюється
        try {
            lecture.subtract(new TimeSpan(10, 0));
        } catch (NegativeTimeSpanException e) {
            System.err.println("NegativeTimeSpanException: " + e.getMessage());
        }
        System.out.println("Інтервал після невдалого віднімання не змінився: " + lecture);

        // 3. Некоректний множник
        try {
            lecture.scale(0);
        } catch (IllegalScaleFactorException e) {
            System.err.println("IllegalScaleFactorException: " + e.getMessage());
        }

        // Усі виключення мають спільний базовий клас, тому можна ловити їх разом
        try {
            new TimeSpan(-1, 0);
        } catch (TimeSpanException e) {
            System.err.println(e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }
}
