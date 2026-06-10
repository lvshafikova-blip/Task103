//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        CreditPaymentService calculator = new CreditPaymentService();

        System.out.println();
        System.out.println("Расчёт ежемесячных платежей по кредиту");
        System.out.println();

        // Пример1: 1 год
        int amount1 = 1_000_000;
        double rate1 = 9.99;
        int months1 = 12;
        int payment1 = calculator.calculate(amount1, rate1, months1);
        printPaymentDetails(amount1, rate1, months1, payment1);

        // Пример2: 2 года
        int amount2 = 1_000_000;
        double rate2 = 9.99;
        int months2 = 24;
        int payment2 = calculator.calculate(amount2, rate2, months2);
        printPaymentDetails(amount2, rate2, months2, payment2);

        // Пример3: 3 года
        int amount3 = 1_000_000;
        double rate3 = 9.99;
        int months3 = 36;
        int payment3 = calculator.calculate(amount3, rate3, months3);
        printPaymentDetails(amount3, rate3, months3, payment3);
    }

    private static void printPaymentDetails(int amount, double rate, int months, int payment) {
        System.out.printf("Сумма: %,d руб.%n", amount);
        System.out.printf("Ставка: %.2f%% годовых%n", rate);
        System.out.printf("Срок: %d месяцев %n", months);
        System.out.printf("Ежемесячный платёж: %,d руб.%n", payment);
        System.out.println();

    }
}