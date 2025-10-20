// очень трудно далось.
public class Main {
    public static void main(String[] args) {
        CreditPaymentService service = new CreditPaymentService();
        double annualPercentage = 9.99; // годовой процент
        double loanAmount = 1_000_000;// сумма кредита
        int oneYear = 12; // один год
        int twoYears = 24; // два года
        int threeYears = 36; // три года


        int monthlyPayment = service.calculate(annualPercentage, loanAmount, oneYear); // платёж на 1 год
        //int monthlyPayment = service.calculate(annualPercentage,loanAmount,threeYears); // платёж на 2 года
        System.out.println("Ежемесячный платёж: " + monthlyPayment + ". Процентная ставка: " + annualPercentage);
    }
}