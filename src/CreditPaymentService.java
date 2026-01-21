public class CreditPaymentService {
    public int calculate(int a, int b) {
        double payment;
        double M = 9.99 / (100 * 12); //ставка по кредиту
        double K = (M * (Math.pow((1 + M), b))) / (Math.pow((1 + M), b) - 1); //Коэффициент K=(M*(1+M)^b)/(1+M)^b)-1

        payment = a * K; //формула расчета платежа: Платеж = Сумма кредита * коэффициент
        return (int) payment;
    }
}
