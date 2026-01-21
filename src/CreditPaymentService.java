public class CreditPaymentService {
    public int calculate(int sumCredit, int timeCredit) {
        double payment;
        double creditRate = 9.99 / (100 * 12); //ставка по кредиту
        double indexCredit = (creditRate * (Math.pow((1 + creditRate), timeCredit))) / (Math.pow((1 + creditRate), timeCredit) - 1); //Индекс кредита

        payment = sumCredit * indexCredit; //формула расчета платежа: Платеж = Сумма кредита * Индекс кредита
        return (int) payment;
    }
}
