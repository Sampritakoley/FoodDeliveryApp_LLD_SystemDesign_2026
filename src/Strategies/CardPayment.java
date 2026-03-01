package Strategies;

public class CardPayment implements PaymentStrategy {

    @Override
    public boolean pay(double amount) {
        System.out.println("Paid " + amount + " via Card");
        return true;
    }
}
