package Strategies;

public class UpiPayment implements PaymentStrategy {

    @Override
    public boolean pay(double amount) {
        System.out.println("Paid " + amount + " via UPI");
        return true;
    }
}
