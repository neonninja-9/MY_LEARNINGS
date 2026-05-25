
public class InterfaceDemo {
    private interface PaymentMethod {
        void pay(int amount);//an abstract method, can't have concrete method
    }

    private static class UpiPayment implements PaymentMethod {
        //@Override is optional
        public void pay(int amount) {
            System.out.println("Paid " + amount + " using UPI");
        }
    }

    private static class CardPayment implements PaymentMethod {
        @Override
        public void pay(int amount) {
            System.out.println("Paid " + amount + " using Card");
        }
    }

    public static void main(String[] args) {
        PaymentMethod payment1 = new UpiPayment();
        PaymentMethod payment2 = new CardPayment();

        payment1.pay(1200);
        payment2.pay(2500);
    }
}
