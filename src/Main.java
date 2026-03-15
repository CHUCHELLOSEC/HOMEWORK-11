import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {
        // Задача 1.
        checkLeapYear(2021); // пример.
        checkLeapYear(2020); // високосный.
        checkLeapYear(1900); // не високосный.
        checkLeapYear(2000); // високосный.

        System.out.println();

        // Задача 2.
        printAppVersionRecommendation(0, 2013); // iOS, старый телефон
        printAppVersionRecommendation(1, 2023); // Android, новый телефон
        printAppVersionRecommendation(0, LocalDate.now().getYear()); // iOS, текущий год

        System.out.println();

        // Задача 3.
        int distance1 = 95;
        int days1 = calculateDeliveryDays(distance1);
        printDeliveryResult(distance1, days1);

        int distance2 = 15;
        int days2 = calculateDeliveryDays(distance2);
        printDeliveryResult(distance2, days2);

        int distance3 = 45;
        int days3 = calculateDeliveryDays(distance3);
        printDeliveryResult(distance3, days3);

        int distance4 = 120;
        int days4 = calculateDeliveryDays(distance4);
        printDeliveryResult(distance4, days4);
    }

    // Задача 1: проверка года на високосность.
    public static void checkLeapYear(int year) {
        boolean isLeap = (year % 4 == 0) && (year % 100 != 0) || (year % 400 == 0);
        if (isLeap) {
            System.out.println(year + " год — високосный год");
        } else {
            System.out.println(year + " год — невисокосный год");
        }
    }

    // Задача 2: рекомендация версии приложения в зависимости от ОС и года выпуска.
    public static void printAppVersionRecommendation(int osType, int deviceYear) {
        int currentYear = LocalDate.now().getYear();
        String osName = (osType == 0) ? "iOS" : "Android";
        String version = (deviceYear < currentYear) ? "облегченную версию" : "обычную версию";
        System.out.println("Установите " + version + " приложения для " + osName + " по ссылке");
    }

    // Задача 3: расчет дней доставки по расстоянию.
    public static int calculateDeliveryDays(int distance) {
        if (distance <= 20) {
            return 1;
        } else if (distance <= 60) {
            return 2;
        } else if (distance <= 100) {
            return 3;
        } else {
            return -1; // доставка невозможна.
        }
    }

    // Вспомогательный метод для вывода результата доставки.
    public static void printDeliveryResult(int distance, int days) {
        if (days == -1) {
            System.out.println("Доставка на расстояние " + distance + " км невозможна");
        } else {
            System.out.println("Потребуется дней: " + days + " для расстояния " + distance + " км");
        }
    }
}