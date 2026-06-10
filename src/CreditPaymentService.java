public class CreditPaymentService {
    public int calculate(int amount, double InterestRate, int months){
        double monthlyInterestRate = InterestRate / 12 / 100;
        double coefficient = Math.pow(1 + monthlyInterestRate, months);
        double monthlyPayment = amount * (monthlyInterestRate * coefficient) / (coefficient - 1);
        return (int) Math.round(monthlyPayment);
    }
}
