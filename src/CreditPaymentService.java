public class CreditPaymentService {
    public int calculate(double annualPercentage, double loanAmount, int oneYear) {
        double percentagePerMonth = (annualPercentage / 100) / 12; //месячная процентная ставка
        double numerator = percentagePerMonth * Math.pow(1 + percentagePerMonth, oneYear); // числитель
        double denominator = Math.pow(1 + percentagePerMonth, oneYear) - 1; // знаменатель
        double price = loanAmount * (numerator / denominator); // расчёт платежа
        return (int) price;

    }
}
